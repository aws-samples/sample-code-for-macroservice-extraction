"""Convert AWS Transform decomposition CSV into domain CSV for the macroservice extractor.

Reads the decomposition.csv output from AWS Transform's Code Decomposition feature,
extracts only the COBOL program names (file type COB/CBL), strips the .cbl extension,
and outputs a domain CSV that can be used with the submodule_split action.

Usage:
    python DecompositionToDomainCSV.py -i <decomposition.csv> -o <output.csv>
    python DecompositionToDomainCSV.py -i <decomposition.csv> -o <output.csv> --skip-domains "Unassigned,Disconnected,Common component"

Input format (AWS Transform decomposition.csv):
    Domain, Name, Path, Cyclomatic Complexity, File type, Seed
    Customers Management,COTRN02C.cbl,...,87,COB,False

Output format (domain CSV for macroservice extractor):
    domain_name
    PROGRAM1
    PROGRAM2
    
    domain_name2
    PROGRAM3
    PROGRAM4
"""

import argparse
import csv
import sys
from pathlib import Path
from collections import defaultdict


COBOL_FILE_TYPES = {"COB", "CBL"}
DEFAULT_SKIP_DOMAINS = {"Unassigned", "Disconnected"}


def read_decomposition_csv(input_path: Path, skip_domains: set[str]) -> dict[str, list[str]]:
    """Read decomposition CSV and extract COBOL program names grouped by domain."""
    domains: dict[str, list[str]] = defaultdict(list)

    with open(input_path, "r") as f:
        reader = csv.reader(f)
        header = next(reader)  # skip header

        for row in reader:
            if len(row) < 6:
                continue

            domain = row[0].strip()
            name = row[1].strip()
            file_type = row[4].strip().upper()

            if domain in skip_domains:
                continue

            if file_type in COBOL_FILE_TYPES:
                # Strip .cbl/.CBL extension and uppercase
                program_name = name.split(".")[0].upper()
                if program_name not in domains[domain]:
                    domains[domain].append(program_name)

    # Sort programs within each domain
    for domain in domains:
        domains[domain].sort()

    return dict(domains)


def write_domain_csv(output_path: Path, domains: dict[str, list[str]]):
    """Write domain CSV in the format expected by the macroservice extractor's submodule_split."""
    with open(output_path, "w") as f:
        first = True
        for domain_name, programs in domains.items():
            if not first:
                f.write("\n")
            f.write(f"{domain_name}\n")
            for program in programs:
                f.write(f"{program}\n")
            first = False


def main():
    parser = argparse.ArgumentParser(
        description="Convert AWS Transform decomposition CSV to domain CSV for macroservice extractor."
    )
    parser.add_argument("-i", "--input", type=Path, required=True,
                        help="Path to AWS Transform decomposition.csv")
    parser.add_argument("-o", "--output", type=Path, required=True,
                        help="Output domain CSV file path")
    parser.add_argument("--skip-domains", type=str, default=None,
                        help='Comma-separated list of domains to skip (default: "Unassigned,Disconnected")')
    parser.add_argument("--include-all", action="store_true",
                        help="Include all domains (don't skip any)")
    args = parser.parse_args()

    if not args.input.exists():
        print(f"Error: Input file not found: {args.input}")
        sys.exit(1)

    if args.include_all:
        skip_domains = set()
    elif args.skip_domains:
        skip_domains = {d.strip() for d in args.skip_domains.split(",")}
    else:
        skip_domains = DEFAULT_SKIP_DOMAINS

    print(f"Reading decomposition from: {args.input}")
    if skip_domains:
        print(f"Skipping domains: {', '.join(skip_domains)}")

    domains = read_decomposition_csv(args.input, skip_domains)

    if not domains:
        print("Error: No COBOL programs found in the decomposition CSV.")
        sys.exit(1)

    print(f"\nDomains found:")
    total = 0
    for domain_name, programs in domains.items():
        print(f"  {domain_name}: {len(programs)} programs")
        total += len(programs)
    print(f"  Total: {total} programs")

    write_domain_csv(args.output, domains)
    print(f"\nDomain CSV written to: {args.output}")


if __name__ == "__main__":
    main()
