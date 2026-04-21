"""Generate a domain CSV by randomly splitting service programs into two groups.

Scans all first-level folders under each library path in the service and entities modules,
builds a dependency graph from Java import statements, merges connected programs into
the same domain, then randomly assigns groups to two domains.

Usage:
    python GenerateDomainCSV.py -c <project_config.yml> -o <output.csv>
    python GenerateDomainCSV.py -c <project_config.yml> -o <output.csv> --domain1 loans --domain2 deposits
"""

import argparse
import random
import re
import sys
from pathlib import Path

import yaml


SKIP_FOLDERS = {"program", "core", "servlet", "restapi", "scheduler", "message", "filters", "startup"}


def _is_infrastructure_folder(name: str) -> bool:
    lower = name.lower()
    if lower in SKIP_FOLDERS:
        return True
    if lower.startswith("common"):
        return True
    return False


def read_project_config(config_path: Path) -> dict:
    with open(config_path, 'r') as f:
        return yaml.safe_load(f)


def get_all_programs(project_path: Path, project_name: str, library_names: list[str]) -> list[str]:
    all_programs: set[str] = set()
    for sub_module in ("entities", "service"):
        for lib_name in library_names:
            source_path = project_path / f"{project_name}-pom" / f"{project_name}-{sub_module}" / "src/main/java" / lib_name
            if source_path.exists():
                for item in source_path.iterdir():
                    if item.is_dir() and not _is_infrastructure_folder(item.name):
                        all_programs.add(item.name.upper())
    return sorted(all_programs)


def build_dependency_graph(project_path: Path, project_name: str, library_names: list[str],
                           all_programs: set[str]) -> dict[str, set[str]]:
    """Scan Java files for import statements and build a program-to-program dependency graph.

    For each program folder, scans all .java files for import lines like:
        import com.company.app.OTHERPROG.something;
    If OTHERPROG is a known program, adds an edge from this program to OTHERPROG.

    Returns:
        dict mapping program_name (upper) -> set of dependent program names (upper)
    """
    # Build a set of known program names (lowercase) for matching
    known_lower = {p.lower() for p in all_programs}
    # Map lowercase -> uppercase for lookup
    lower_to_upper = {p.lower(): p for p in all_programs}

    # Build set of library prefixes for import matching (e.g., "com.company.app")
    lib_prefixes = [lib.replace("/", ".") for lib in library_names]

    graph: dict[str, set[str]] = {p: set() for p in all_programs}

    import_pattern = re.compile(r'^import\s+([\w.]+);')

    for sub_module in ("entities", "service"):
        for lib_name in library_names:
            lib_prefix = lib_name.replace("/", ".")
            source_path = (project_path / f"{project_name}-pom" / f"{project_name}-{sub_module}"
                          / "src/main/java" / lib_name)
            if not source_path.exists():
                continue

            for program_dir in source_path.iterdir():
                if not program_dir.is_dir() or _is_infrastructure_folder(program_dir.name):
                    continue
                prog_name = program_dir.name.upper()
                if prog_name not in graph:
                    continue

                # Scan all java files in this program folder
                for java_file in program_dir.rglob("*.java"):
                    try:
                        content = java_file.read_text(encoding="utf-8", errors="ignore")
                    except Exception:
                        continue

                    for line in content.split("\n"):
                        match = import_pattern.match(line.strip())
                        if not match:
                            continue
                        import_path = match.group(1)

                        # Check if import references another known program
                        for prefix in lib_prefixes:
                            if import_path.startswith(prefix + "."):
                                remainder = import_path[len(prefix) + 1:]
                                # First segment after library prefix is the program folder
                                imported_prog = remainder.split(".")[0].lower()
                                if imported_prog in known_lower and imported_prog != prog_name.lower():
                                    graph[prog_name].add(lower_to_upper[imported_prog])

    return graph


class UnionFind:
    """Simple union-find for grouping connected programs."""
    def __init__(self, items: list[str]):
        self.parent = {item: item for item in items}

    def find(self, x: str) -> str:
        while self.parent[x] != x:
            self.parent[x] = self.parent[self.parent[x]]
            x = self.parent[x]
        return x

    def union(self, a: str, b: str):
        ra, rb = self.find(a), self.find(b)
        if ra != rb:
            self.parent[ra] = rb

    def groups(self) -> dict[str, list[str]]:
        result: dict[str, list[str]] = {}
        for item in self.parent:
            root = self.find(item)
            if root not in result:
                result[root] = []
            result[root].append(item)
        return result


def merge_dependent_programs(programs: list[str], graph: dict[str, set[str]]) -> list[list[str]]:
    """Use union-find to merge programs that depend on each other into groups."""
    uf = UnionFind(programs)
    for prog, deps in graph.items():
        for dep in deps:
            if dep in uf.parent:
                uf.union(prog, dep)

    return sorted(uf.groups().values(), key=lambda g: len(g), reverse=True)


def write_domain_csv(output_path: Path, domains: dict[str, list[str]]):
    with open(output_path, 'w') as f:
        for domain_name, programs in domains.items():
            for prog in programs:
                f.write(f"{domain_name},{prog}\n")


def main():
    parser = argparse.ArgumentParser(description="Generate a domain CSV by splitting service programs into N groups.")
    parser.add_argument('-c', '--config', type=Path, required=True, help="Path to project_config.yml")
    parser.add_argument('-o', '--output', type=Path, required=True, help="Output CSV file path")
    parser.add_argument('-n', '--num-domains', type=int, default=2, help="Number of domains to generate (default: 2)")
    parser.add_argument('--prefix', type=str, default="domain", help="Domain name prefix (default: domain)")
    parser.add_argument('--names', type=str, nargs='+', default=None, help="Custom domain names separated by spaces (e.g., --names loans deposits payments)")
    parser.add_argument('--seed', type=int, default=None, help="Random seed for reproducibility")
    args = parser.parse_args()

    if not args.config.exists():
        print(f"Error: Config file not found: {args.config}")
        sys.exit(1)

    if args.num_domains < 1:
        print("Error: Number of domains must be at least 1.")
        sys.exit(1)

    config = read_project_config(args.config)
    project_path = Path(config['project_path'])
    project_name = config['project_name']

    raw_lib = config['project_library_name']
    if isinstance(raw_lib, list):
        library_names = [str(x) for x in raw_lib]
    else:
        library_names = [str(raw_lib)]

    programs = get_all_programs(project_path, project_name, library_names)

    if not programs:
        print("Error: No programs found in the service module.")
        sys.exit(1)

    print(f"Found {len(programs)} programs across {len(library_names)} library path(s).")

    # Build dependency graph from import statements
    print("Scanning Java imports to build dependency graph...")
    graph = build_dependency_graph(project_path, project_name, library_names, set(programs))

    dep_count = sum(len(deps) for deps in graph.values())
    print(f"Found {dep_count} cross-program dependencies.")

    # Merge connected programs into groups
    groups = merge_dependent_programs(programs, graph)
    print(f"Merged into {len(groups)} dependency groups.")

    # Assign groups to N domains — balance by program count
    if args.seed is not None:
        random.seed(args.seed)
    random.shuffle(groups)

    # Generate domain names
    if args.names:
        domain_names = args.names
    else:
        domain_names = [f"{args.prefix}-{chr(65 + i)}" if args.num_domains <= 26
                        else f"{args.prefix}-{i+1}" for i in range(args.num_domains)]

    domains: dict[str, list[str]] = {name: [] for name in domain_names}

    for group in groups:
        # Add to the smallest domain to balance
        smallest = min(domain_names, key=lambda d: len(domains[d]))
        domains[smallest].extend(sorted(group))

    for name in domain_names:
        domains[name].sort()
        print(f"  {name}: {len(domains[name])} programs")

    write_domain_csv(args.output, domains)
    print(f"Domain CSV written to: {args.output}")


if __name__ == "__main__":
    main()
