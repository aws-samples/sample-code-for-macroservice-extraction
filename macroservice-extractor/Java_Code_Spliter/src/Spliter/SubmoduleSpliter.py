from pathlib import Path
import shutil
import xml.etree.ElementTree as ET

from Spliter.BaseCopySpliter import BaseCopySpliter
from dataClass.Split import Split
from dataClass.SubmoduleSplitResult import SubmoduleSplitResult
from utils.Constants import JAVA_SOURCE_PATH, POM_SUFFIX
from utils.Enums import SubProjects
from utils.Errors import FileOrFolderNotFoundException
from utils.Logger import get_logger

logger = get_logger("Java Code Spliter")


class SubmoduleSpliter(BaseCopySpliter):

    # Files that belong exclusively in the main-service WAR project (not copied to domain or shared projects)
    MAIN_SERVICE_ONLY_PATTERNS: set[str] = {"RegisterDAO", "DataVerificationHelper", "EntityUtilsWrapper", "LDAReader"}
    # Infrastructure folders that go in main-service
    MAIN_SERVICE_INFRA_FOLDERS: set[str] = {"servlet", "restapi", "scheduler", "filters", "startup"}

    def __init__(self, workspace_path: Path, csv_path: Path, project_name: str,
                 project_path: Path, groovies_path: Path, library_name: str,
                 domain_csv_path: Path,
                 modules: set[str] = {SubProjects.ENTITIES.value, SubProjects.SERVICE.value},
                 to_split_screen: bool = False,
                 runtime_included_dict: dict[str, set[str]] = dict(),
                 daos: set[str] = set(),
                 library_names: list[str] = None):
        super().__init__(workspace_path, csv_path, project_name, project_path,
                         groovies_path, library_name, modules, to_split_screen,
                         runtime_included_dict, daos)
        self.domain_csv_path = domain_csv_path
        # Multiple library paths — defaults to [library_name] if not provided
        self.library_names = library_names if library_names else [library_name]
        # Pre-build lookup: program_name (upper) → set of library paths where it exists
        self._program_library_map: dict[str, dict[str, set[str]]] = {}
        self._build_program_library_map()

    def _build_program_library_map(self) -> None:
        """Pre-scan source directories to map program names to their library paths.

        Builds self._program_library_map[sub_module][program_upper] = {lib_name, ...}
        so copy methods can skip library paths that don't contain a given program.
        """
        for sub_module in ("entities", "service"):
            self._program_library_map[sub_module] = {}
            for lib_name in self.library_names:
                source_path = (
                    self.project_path
                    / f"{self.project_name}{POM_SUFFIX}"
                    / f"{self.project_name}-{sub_module}"
                    / JAVA_SOURCE_PATH
                    / lib_name
                )
                if source_path.exists():
                    for item in source_path.iterdir():
                        if item.is_dir():
                            key = item.name.upper()
                            if key not in self._program_library_map[sub_module]:
                                self._program_library_map[sub_module][key] = set()
                            self._program_library_map[sub_module][key].add(lib_name)

    def _get_library_names_for_programs(self, programs: set[str], sub_module: str) -> set[str]:
        """Return only the library paths that contain at least one of the given programs."""
        relevant_libs: set[str] = set()
        module_map = self._program_library_map.get(sub_module, {})
        for prog in programs:
            # Check both the raw name and uppercase
            for key in (prog, prog.upper(), prog.split(".")[-1].upper() if "." in prog else ""):
                if key in module_map:
                    relevant_libs.update(module_map[key])
        # If we can't determine, fall back to all
        if not relevant_libs:
            relevant_libs = set(self.library_names)
        return relevant_libs

    # Folders that should never be copied by _copy_program_folders (they're handled elsewhere)
    _SKIP_PROGRAM_FOLDERS: set[str] = {"program", "common", "core", "message", "servlet",
                                        "restapi", "scheduler", "filters", "startup"}

    def _copy_program_folders(self, program_deps: set[str], dest_java_path: Path, source_java_path: Path) -> None:
        """Copy program folders that exist as directories under the source path.

        For programs like EXT3R1 in natural/, the source has a folder Ext3r1/ with
        subfolders (service/impl/, statemachine/, etc.). This method finds matching
        folders and copies them entirely, EXCLUDING dao/dbo subfolders and
        infrastructure folders. Preserves original folder casing.
        """
        target_names: set[str] = set()
        for dep in program_deps:
            target_names.add(dep.split(".")[0].lower())

        # Remove infrastructure folder names that shouldn't be matched
        target_names -= self._SKIP_PROGRAM_FOLDERS
        # Also remove common* patterns
        target_names = {n for n in target_names if not n.startswith("common")}

        if not source_java_path.exists():
            return
        for source_folder in source_java_path.iterdir():
            if not source_folder.is_dir():
                continue
            if source_folder.name.lower() not in target_names:
                continue
            for item in source_folder.rglob("*"):
                if not item.is_file():
                    continue
                relative = item.relative_to(source_java_path)
                if any(part.lower() == "dao" or part.lower() == "dbo" for part in relative.parts):
                    continue
                dest = dest_java_path / relative
                if not dest.exists():
                    dest.parent.mkdir(parents=True, exist_ok=True)
                    self._copy_file(item, dest)

    def _copy_file(self, source: Path, destination: Path) -> None:
        shutil.copy2(source, destination)

    def _copy_folder(self, source: Path, destination: Path) -> None:
        shutil.copytree(source, destination)

    def _copy_web_file(self, source: Path, destination: Path) -> None:
        if source.is_dir():
            shutil.copytree(source, destination)
        else:
            shutil.copy2(source, destination)

    def _copy_general_file(self, source: Path, destination: Path) -> None:
        shutil.copy2(source, destination)

    def split_all(self, modules: set[str], programs: set[str],
                  new_project_path: Path, skip_dependencies: bool = False,
                  common_programs: set[str] = set()) -> SubmoduleSplitResult:
        # 1. Parse domain CSV
        domain_programs: dict[str, list[str]] = self._parse_domain_csv()

        # 2. Resolve dependencies per domain
        domain_splits: dict[str, Split] = {}
        for domain_name, prog_list in domain_programs.items():
            logger.info(f"Loading dependencies for domain '{domain_name}'...")
            split = self._load_dependencies(set(prog_list), skip_dependencies, common_programs)
            # Store raw program names for _copy_program_folders (case-insensitive matching)
            # Don't inject into program_dependencies — _copy_java would create wrong-case paths
            split._raw_program_names = set(prog.lower() for prog in prog_list)
            domain_splits[domain_name] = split

        # 3. Detect cross-domain shared classes
        shared_entity_classes, shared_service_classes = self._detect_shared_classes(domain_splits)

        # 4. Create extraction directory
        new_project_path.mkdir(parents=True, exist_ok=True)

        # 5. Build module names in build order
        sorted_domains = sorted(domain_splits.keys())

        all_module_names: list[str] = []
        shared_dao_name = f"{self.project_name}-shared-dao"
        shared_common_name = f"{self.project_name}-shared-common"
        shared_vo_name = f"{self.project_name}-shared-vo"
        main_service_name = f"{self.project_name}-main-service"

        all_module_names.append(shared_dao_name)
        all_module_names.append(shared_common_name)
        all_module_names.append(shared_vo_name)
        all_module_names.append(main_service_name)
        for domain in sorted_domains:
            all_module_names.append(f"{self.project_name}-{domain}-entities")
        for domain in sorted_domains:
            all_module_names.append(f"{self.project_name}-{domain}-service")

        # 6. Copy shared DAO project (only dao folders from entities)
        logger.info("Copying shared DAO project...")
        self._copy_shared_dao_project(shared_entity_classes, new_project_path)

        # 7. Copy shared common project (common/ folders minus dao and screen/support)
        logger.info("Copying shared common project...")
        self._copy_shared_common_project(new_project_path)

        # 8. Copy shared VO project (screen support files only)
        logger.info("Copying shared VO project...")
        self._copy_shared_vo_project(shared_service_classes, new_project_path)

        # 9. Copy per-domain entity and service projects
        for domain in sorted_domains:
            logger.info(f"Copying domain entity project for '{domain}'...")
            self._copy_domain_entity_project(domain, domain_splits[domain], new_project_path)
            logger.info(f"Copying domain service project for '{domain}'...")
            self._copy_domain_service_project(domain, domain_splits[domain], new_project_path)

        # 10. Collect all JAR module names — main-service depends on everything
        all_jar_modules: list[str] = [shared_dao_name, shared_common_name, shared_vo_name]
        for domain in sorted_domains:
            all_jar_modules.append(f"{self.project_name}-{domain}-entities")
        for domain in sorted_domains:
            all_jar_modules.append(f"{self.project_name}-{domain}-service")

        # 11. Copy main service project
        logger.info("Copying main service project...")
        self._copy_main_service_project(all_jar_modules, new_project_path)

        # 11b. Copy web and tools modules as-is (not split, just full copies)
        for extra_module in ("web", "tools"):
            module_name = f"{self.project_name}-{extra_module}"
            module_source = self.project_path / f"{self.project_name}{POM_SUFFIX}" / module_name
            if module_source.exists():
                logger.info(f"Copying {extra_module} module...")
                module_dest = new_project_path / module_name
                self._copy_folder(module_source, module_dest)
                all_module_names.append(module_name)
            else:
                logger.warning(f"{extra_module} module not found at {module_source}, skipping.")

        # 11c. Copy unextracted module — any files not assigned to a domain or shared project
        logger.info("Copying unextracted files...")
        all_placed_classes: set[str] = set()
        all_placed_classes.update(shared_entity_classes)
        all_placed_classes.update(shared_service_classes)
        all_placed_classes.update(self.MAIN_SERVICE_ONLY_PATTERNS)
        for split in domain_splits.values():
            for module_deps in split.program_dependencies.values():
                all_placed_classes.update(module_deps)
            # Also add raw program names for folder-level matching
            raw_names = getattr(split, '_raw_program_names', set())
            all_placed_classes.update(raw_names)

        unextracted_name = self._copy_unextracted_project(all_placed_classes, all_jar_modules, new_project_path)
        if unextracted_name is not None:
            all_jar_modules.append(unextracted_name)
            all_module_names.insert(-1, unextracted_name)
            main_service_pom = new_project_path / f"{self.project_name}-main-service" / "pom.xml"
            if main_service_pom.exists():
                self._add_dependency_to_pom(main_service_pom, unextracted_name)

        # 12. Clean up empty library directories in all modules
        logger.info("Cleaning up empty library directories...")
        self._cleanup_empty_library_dirs(new_project_path)

        # 13. Generate parent POM
        logger.info("Generating parent POM...")
        self._generate_parent_pom(new_project_path, all_module_names)

        # 13. Collect all DAOs across domains
        all_daos: set[str] = set()
        for split in domain_splits.values():
            all_daos.update(split.DAOs)

        return SubmoduleSplitResult(
            domain_splits=domain_splits,
            shared_entity_classes=shared_entity_classes,
            shared_service_classes=shared_service_classes,
            all_daos=all_daos,
            generated_modules=all_module_names,
        )

    def _detect_shared_classes(
        self, domain_splits: dict[str, "Split"]
    ) -> tuple[set[str], set[str]]:
        """Detect classes shared across domains and remove them from domain splits.

        For each module (entities, service), counts how many domains reference each
        class path. Classes referenced by ≥ 2 domains are "shared". DAO classes
        (from split.DAOs) always go to the Shared DAO Project regardless of count.
        Shared classes are removed from each domain's program_dependencies.

        Args:
            domain_splits: Mapping of domain name → Split object.

        Returns:
            (shared_entity_classes, shared_service_classes) — sets of class paths
            that belong to the shared projects.
        """
        from collections import Counter

        entities_module = SubProjects.ENTITIES.value
        service_module = SubProjects.SERVICE.value

        # Collect all DAO class paths across all domains
        all_dao_paths: set[str] = set()
        for split in domain_splits.values():
            all_dao_paths.update(split.DAOs)

        # Count how many domains reference each class path per module
        entities_counter: Counter[str] = Counter()
        service_counter: Counter[str] = Counter()

        for split in domain_splits.values():
            for cls in split.program_dependencies.get(entities_module, set()):
                entities_counter[cls] += 1
            for cls in split.program_dependencies.get(service_module, set()):
                service_counter[cls] += 1

        # Classes referenced by ≥ 2 domains are shared
        shared_entity_classes: set[str] = {
            cls for cls, count in entities_counter.items() if count >= 2
        }
        shared_service_classes: set[str] = {
            cls for cls, count in service_counter.items() if count >= 2
        }

        # DAO classes always go to Shared DAO Project — add them to shared entities
        shared_entity_classes.update(all_dao_paths)

        # Exclude main-service-only files from shared sets
        for pattern in self.MAIN_SERVICE_ONLY_PATTERNS:
            shared_entity_classes.discard(pattern)
            shared_service_classes.discard(pattern)

        # Remove shared classes from each domain's program_dependencies
        # Also remove main-service-only files from domain splits — they belong only in main-service
        for split in domain_splits.values():
            if entities_module in split.program_dependencies:
                split.program_dependencies[entities_module] -= shared_entity_classes
                split.program_dependencies[entities_module] -= self.MAIN_SERVICE_ONLY_PATTERNS
            if service_module in split.program_dependencies:
                split.program_dependencies[service_module] -= shared_service_classes
                split.program_dependencies[service_module] -= self.MAIN_SERVICE_ONLY_PATTERNS

        return shared_entity_classes, shared_service_classes

    def _get_all_source_programs(self) -> set[str]:
        """Scan the source entities and service modules for all program folder names.

        Scans all library paths and both entities/service modules to find
        program folders (first-level directories that aren't known infrastructure folders).

        Returns:
            Set of program folder names (uppercase) found in the source.
        """
        all_programs: set[str] = set()
        skip_folders = {"program", "common", "core", "servlet", "restapi", "scheduler", "message", "filters", "startup"}
        for sub_module in ("entities", "service"):
            for lib_name in self.library_names:
                source_path = (
                    self.project_path
                    / f"{self.project_name}{POM_SUFFIX}"
                    / f"{self.project_name}-{sub_module}"
                    / JAVA_SOURCE_PATH
                    / lib_name
                )
                if source_path.exists():
                    for item in source_path.iterdir():
                        if item.is_dir() and item.name.lower() not in skip_folders:
                            all_programs.add(item.name.upper())
        return all_programs

    def _parse_domain_csv(self) -> dict[str, list[str]]:
        """Parse the domain CSV file into a mapping of domain name to program names.

        Supports two formats:
        1. Comma-separated: each line is "domain,program" (new format)
        2. Group-based: domain name on its own line, programs below, blank line between groups (legacy)

        Supports wildcard patterns (e.g., CO* matches all programs starting with CO).

        Returns:
            dict[str, list[str]]: Mapping of domain name to list of program names.

        Raises:
            FileOrFolderNotFoundException: If the domain CSV file does not exist.
        """
        if not self.domain_csv_path.exists():
            raise FileOrFolderNotFoundException(str(self.domain_csv_path))

        with open(self.domain_csv_path, 'r') as f:
            content = f.read()

        lines = content.splitlines()

        # Detect format: if any non-blank line contains a comma, use comma-separated format
        is_comma_format = any(',' in line for line in lines if line.strip())

        if is_comma_format:
            raw_domain_map: dict[str, list[str]] = {}
            for line in lines:
                stripped = line.strip()
                if not stripped:
                    continue
                parts = stripped.split(',', 1)
                if len(parts) != 2:
                    continue
                domain_name = parts[0].strip()
                program = parts[1].strip()
                if not domain_name or not program:
                    continue
                if domain_name not in raw_domain_map:
                    raw_domain_map[domain_name] = []
                raw_domain_map[domain_name].append(program)
        else:
            # Legacy group-based format
            groups: list[list[str]] = []
            current_group: list[str] = []
            for line in lines:
                stripped = line.strip()
                if stripped == '':
                    if current_group:
                        groups.append(current_group)
                        current_group = []
                else:
                    current_group.append(stripped)
            if current_group:
                groups.append(current_group)

            raw_domain_map = {}
            for group in groups:
                domain_name = group[0]
                programs = group[1:]
                if not programs:
                    logger.warning(f"Domain '{domain_name}' has no programs, skipping.")
                    continue
                raw_domain_map[domain_name] = programs

        # Expand wildcards
        has_wildcards = any('*' in prog for progs in raw_domain_map.values() for prog in progs)
        all_source_programs: set[str] = set()
        if has_wildcards:
            all_source_programs = self._get_all_source_programs()

        domain_map: dict[str, list[str]] = {}
        for domain_name, raw_programs in raw_domain_map.items():
            expanded_programs: list[str] = []
            for prog in raw_programs:
                if '*' in prog:
                    import fnmatch
                    pattern = prog.upper()
                    matches = sorted([p for p in all_source_programs if fnmatch.fnmatch(p, pattern)])
                    if matches:
                        logger.info(f"Wildcard '{prog}' expanded to {len(matches)} programs in domain '{domain_name}'.")
                        expanded_programs.extend(matches)
                    else:
                        logger.warning(f"Wildcard '{prog}' matched no programs in domain '{domain_name}'.")
                else:
                    expanded_programs.append(prog)

            if not expanded_programs:
                logger.warning(f"Domain '{domain_name}' has no programs after expansion, skipping.")
                continue

            domain_map[domain_name] = expanded_programs

        return domain_map

    def _generate_parent_pom(self, extraction_path: Path, all_module_names: list[str]) -> None:
        """Write a parent POM at extraction_path/pom.xml listing all modules.

        Uses the original project's POM as a template, clears existing <modules>
        entries, and adds all module names in the order provided by the caller
        (which is expected to be build order).

        Args:
            extraction_path: Directory where the parent pom.xml will be written.
            all_module_names: Ordered list of module directory names.
        """
        ns = "http://maven.apache.org/POM/4.0.0"
        ET.register_namespace("", ns)

        source_pom_path = self.project_path / f"{self.project_name}-pom" / "pom.xml"
        tree = ET.parse(source_pom_path)
        root = tree.getroot()

        # Find or create <modules> element
        modules_elem = root.find(f"{{{ns}}}modules")
        if modules_elem is None:
            modules_elem = ET.SubElement(root, "modules")
        else:
            modules_elem.clear()

        # Add all module names in the provided order
        for module_name in all_module_names:
            module_el = ET.SubElement(modules_elem, "module")
            module_el.text = module_name

        ET.indent(tree, "\t")
        tree.write(extraction_path / "pom.xml", xml_declaration=True, encoding="UTF-8")

    def _read_parent_pom_info(self) -> tuple[str, str]:
        """Read groupId and version from the source project's parent POM.

        Returns:
            (groupId, version) as literal strings from the source POM.
        """
        ns = "http://maven.apache.org/POM/4.0.0"
        source_pom_path = self.project_path / f"{self.project_name}-pom" / "pom.xml"
        tree = ET.parse(source_pom_path)
        root = tree.getroot()

        group_id_elem = root.find(f"{{{ns}}}groupId")
        version_elem = root.find(f"{{{ns}}}version")

        group_id = group_id_elem.text if group_id_elem is not None else "com.example"
        version = version_elem.text if version_elem is not None else "1.0.0"

        return group_id, version

    def _generate_module_pom(self, module_path: Path, artifact_id: str,
                             packaging: str, dependencies: list[str],
                             source_module: str = "service") -> None:
        """Write a module POM at module_path/pom.xml.

        Copies the original module POM (entities or service) as a base to preserve
        all external dependencies (Gapwalk, Spring, etc.), then updates the
        artifactId, packaging, and adds inter-module dependencies.

        Args:
            module_path: Directory where the module pom.xml will be written.
            artifact_id: The Maven artifactId for this module.
            packaging: Maven packaging type ("jar" or "war").
            dependencies: List of artifactId strings this module depends on.
            source_module: Which original module POM to use as base ("entities" or "service").
        """
        ns = "http://maven.apache.org/POM/4.0.0"
        ET.register_namespace("", ns)

        group_id, version = self._read_parent_pom_info()

        # Try to use the original module POM as a base to preserve external dependencies
        source_pom_path = (
            self.project_path
            / f"{self.project_name}-pom"
            / f"{self.project_name}-{source_module}"
            / "pom.xml"
        )

        if source_pom_path.exists():
            tree = ET.parse(source_pom_path)
            root = tree.getroot()

            # Update artifactId
            artifact_elem = root.find(f"{{{ns}}}artifactId")
            if artifact_elem is None:
                artifact_elem = ET.SubElement(root, "artifactId")
            artifact_elem.text = artifact_id

            # Update packaging
            packaging_elem = root.find(f"{{{ns}}}packaging")
            if packaging_elem is None:
                packaging_elem = ET.SubElement(root, "packaging")
            packaging_elem.text = packaging

            # Add inter-module dependencies
            deps_elem = root.find(f"{{{ns}}}dependencies")
            if deps_elem is None:
                deps_elem = ET.SubElement(root, "dependencies")

            for dep_artifact_id in dependencies:
                dep_elem = ET.SubElement(deps_elem, "dependency")
                ET.SubElement(dep_elem, "groupId").text = "${project.groupId}"
                ET.SubElement(dep_elem, "artifactId").text = dep_artifact_id
                ET.SubElement(dep_elem, "version").text = "${project.version}"

            # Remove any self-referencing dependency
            for dep in list(deps_elem.findall(f"{{{ns}}}dependency")):
                dep_aid = dep.find(f"{{{ns}}}artifactId")
                if dep_aid is not None:
                    # Remove self-reference
                    if dep_aid.text == artifact_id:
                        deps_elem.remove(dep)
                    # Remove references to the original monolithic modules
                    elif dep_aid.text == f"{self.project_name}-entities":
                        deps_elem.remove(dep)
                    elif dep_aid.text == f"{self.project_name}-service":
                        deps_elem.remove(dep)
        else:
            # Fallback: generate from scratch if source POM doesn't exist
            root = ET.Element(f"{{{ns}}}project")
            root.set("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance")
            root.set("xsi:schemaLocation",
                     "http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd")

            ET.SubElement(root, "modelVersion").text = "4.0.0"

            parent_elem = ET.SubElement(root, "parent")
            ET.SubElement(parent_elem, "groupId").text = group_id
            ET.SubElement(parent_elem, "artifactId").text = f"{self.project_name}-pom"
            ET.SubElement(parent_elem, "version").text = version

            ET.SubElement(root, "artifactId").text = artifact_id
            ET.SubElement(root, "packaging").text = packaging

            deps_elem = ET.SubElement(root, "dependencies")
            for dep_artifact_id in dependencies:
                dep_elem = ET.SubElement(deps_elem, "dependency")
                ET.SubElement(dep_elem, "groupId").text = "${project.groupId}"
                ET.SubElement(dep_elem, "artifactId").text = dep_artifact_id
                ET.SubElement(dep_elem, "version").text = "${project.version}"

            tree = ET.ElementTree(root)

        ET.indent(tree, "\t")
        module_path.mkdir(parents=True, exist_ok=True)
        tree.write(module_path / "pom.xml", xml_declaration=True, encoding="UTF-8")

    def _copy_domain_entity_project(self, domain: str, split: Split, extraction_path: Path) -> str:
        artifact_id = f"{self.project_name}-{domain}-entities"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        # Scan ALL library paths — programs may exist under natural/selcopy even if
        # the dependency resolver only found them under the primary library
        for lib_name in self.library_names:
            new_module_java_path = module_path / JAVA_SOURCE_PATH / lib_name
            new_module_java_path.mkdir(parents=True, exist_ok=True)

            source_entities_java_path = (
                self.project_path
                / f"{self.project_name}{POM_SUFFIX}"
                / f"{self.project_name}-entities"
                / JAVA_SOURCE_PATH
                / lib_name
            )

            if source_entities_java_path.exists():
                self._copy_java(
                    split.program_dependencies["entities"],
                    new_module_java_path,
                    source_entities_java_path,
                )
                # Also copy program folders directly (for natural/selcopy style)
                raw_names = getattr(split, '_raw_program_names', set())
                self._copy_program_folders(
                    raw_names | split.program_dependencies["entities"],
                    new_module_java_path,
                    source_entities_java_path,
                )

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[f"{self.project_name}-shared-dao", f"{self.project_name}-shared-common"],
            source_module="entities",
        )

        return artifact_id

    def _copy_domain_service_project(self, domain: str, split: Split, extraction_path: Path) -> str:
        artifact_id = f"{self.project_name}-{domain}-service"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        # Scan ALL library paths — programs may exist under natural/selcopy
        for lib_name in self.library_names:
            new_module_java_path = module_path / JAVA_SOURCE_PATH / lib_name
            new_module_java_path.mkdir(parents=True, exist_ok=True)

            source_service_java_path = (
                self.project_path
                / f"{self.project_name}{POM_SUFFIX}"
                / f"{self.project_name}-service"
                / JAVA_SOURCE_PATH
                / lib_name
            )

            if source_service_java_path.exists():
                # Filter out program.* and common* dependencies — they're in main-service/shared-common
                filtered_deps = {d for d in split.program_dependencies["service"]
                                if not d.startswith("program.") and not d.startswith("program/")
                                and not d.startswith("common")
                                and d.lower() != "program"}
                self._copy_java(
                    filtered_deps,
                    new_module_java_path,
                    source_service_java_path,
                )
                raw_names = getattr(split, '_raw_program_names', set())
                self._copy_program_folders(
                    raw_names | filtered_deps,
                    new_module_java_path,
                    source_service_java_path,
                )

                # Safety: remove program/ folder if it got copied by _copy_java
                program_in_dest = new_module_java_path / "program"
                if program_in_dest.exists():
                    shutil.rmtree(program_in_dest)

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[
                f"{self.project_name}-shared-common",
                f"{self.project_name}-shared-vo",
                f"{self.project_name}-{domain}-entities",
            ],
        )

        return artifact_id

    def _copy_shared_dao_project(self, shared_entity_classes: set[str], extraction_path: Path) -> str:
        """Create the shared DAO project containing DAO and DBO files.

        Copies files from folders containing 'dao' or 'dbo' in the path under
        the entities module (e.g., arxpt1/business/model/data/dao/,
        arxpt1/business/model/data/dbo/, common/business/file/support/dao/).
        Full path is preserved in the output.
        """
        artifact_id = f"{self.project_name}-shared-dao"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        for lib_name in self.library_names:
            new_module_java_path = module_path / JAVA_SOURCE_PATH / lib_name
            new_module_java_path.mkdir(parents=True, exist_ok=True)

            source_entities_java_path = (
                self.project_path
                / f"{self.project_name}{POM_SUFFIX}"
                / f"{self.project_name}-entities"
                / JAVA_SOURCE_PATH
                / lib_name
            )

            if source_entities_java_path.exists():
                for item in source_entities_java_path.rglob("*"):
                    if not item.is_file():
                        continue
                    relative = item.relative_to(source_entities_java_path)
                    # Check if any part of the path is exactly "dao" or "dbo" (folder names)
                    if any(part.lower() == "dao" or part.lower() == "dbo" for part in relative.parts):
                        dest = new_module_java_path / relative
                        if not dest.exists():
                            dest.parent.mkdir(parents=True, exist_ok=True)
                            self._copy_file(item, dest)

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[],
            source_module="entities",
        )

        return artifact_id

    def _copy_shared_vo_project(self, shared_service_classes: set[str], extraction_path: Path) -> str:
        """Create the shared VO project containing ONLY screen support files.

        Copies files from common/business/screen/support/ paths in both entities and service.
        """
        artifact_id = f"{self.project_name}-shared-vo"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        for sub_module in ("entities", "service"):
            for lib_name in self.library_names:
                new_module_java_path = module_path / JAVA_SOURCE_PATH / lib_name
                new_module_java_path.mkdir(parents=True, exist_ok=True)

                source_java_path = (
                    self.project_path
                    / f"{self.project_name}{POM_SUFFIX}"
                    / f"{self.project_name}-{sub_module}"
                    / JAVA_SOURCE_PATH
                    / lib_name
                )

                if source_java_path.exists():
                    # Walk and copy only files under paths containing "screen/support"
                    for item in source_java_path.rglob("*"):
                        if not item.is_file():
                            continue
                        relative = item.relative_to(source_java_path)
                        rel_str = str(relative).replace("\\", "/").lower()
                        if "screen" in rel_str and "support" in rel_str:
                            dest = new_module_java_path / relative
                            if not dest.exists():
                                dest.parent.mkdir(parents=True, exist_ok=True)
                                self._copy_file(item, dest)

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[f"{self.project_name}-shared-dao", f"{self.project_name}-shared-common"],
        )

        return artifact_id

    def _copy_shared_common_project(self, extraction_path: Path) -> str:
        """Create the shared common project containing common/ and commonN/ folders.

        Copies common/, common1/, common2/, etc. from both entities and service,
        EXCLUDING dao folders (shared-dao) and screen/support (shared-vo).
        Also copies core/ and message/ infrastructure folders.
        """
        artifact_id = f"{self.project_name}-shared-common"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        for sub_module in ("entities", "service"):
            for lib_name in self.library_names:
                new_module_java_path = module_path / JAVA_SOURCE_PATH / lib_name
                new_module_java_path.mkdir(parents=True, exist_ok=True)

                source_java_path = (
                    self.project_path
                    / f"{self.project_name}{POM_SUFFIX}"
                    / f"{self.project_name}-{sub_module}"
                    / JAVA_SOURCE_PATH
                    / lib_name
                )

                if not source_java_path.exists():
                    continue

                # Copy all folders starting with "common" (common, common1, common2, etc.)
                for folder in source_java_path.iterdir():
                    if folder.is_dir() and folder.name.lower().startswith("common"):
                        for item in folder.rglob("*"):
                            if not item.is_file():
                                continue
                            relative = item.relative_to(source_java_path)
                            rel_str = str(relative).replace("\\", "/").lower()
                            # Skip DAO/DBO folders (they go in shared-dao)
                            rel_parts_check = [p.lower() for p in relative.parts]
                            if any(p == "dao" or p == "dbo" for p in rel_parts_check):
                                continue
                            # Skip screen support files (they go in shared-vo)
                            if "screen" in rel_str and "support" in rel_str:
                                continue
                            dest = new_module_java_path / relative
                            if not dest.exists():
                                dest.parent.mkdir(parents=True, exist_ok=True)
                                self._copy_file(item, dest)

                # Also copy core/ and message/ infrastructure folders
                for infra_folder in ("core", "message"):
                    infra_src = source_java_path / infra_folder
                    if infra_src.exists():
                        infra_dest = new_module_java_path / infra_folder
                        if not infra_dest.exists():
                            self._copy_folder(infra_src, infra_dest)
                        else:
                            for item in infra_src.iterdir():
                                dest = infra_dest / item.name
                                if not dest.exists():
                                    if item.is_file():
                                        self._copy_file(item, dest)
                                    elif item.is_dir():
                                        self._copy_folder(item, dest)

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[f"{self.project_name}-shared-dao"],
            source_module="entities",
        )

        return artifact_id

    def _copy_main_service_project(self, all_jar_modules: list[str], extraction_path: Path) -> str:
        artifact_id = f"{self.project_name}-main-service"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        for lib_name in self.library_names:
            new_module_java_path = module_path / JAVA_SOURCE_PATH / lib_name
            new_module_java_path.mkdir(parents=True, exist_ok=True)

            source_service_java_path = (
                self.project_path
                / f"{self.project_name}{POM_SUFFIX}"
                / f"{self.project_name}-service"
                / JAVA_SOURCE_PATH
                / lib_name
            )

            # Copy all files directly in the library_name directory to main-service
            if source_service_java_path.exists():
                for item in source_service_java_path.iterdir():
                    if item.is_file():
                        dest = new_module_java_path / item.name
                        if not dest.exists():
                            self._copy_file(item, dest)

                # Copy program/ directory (program classes, utils, SpringBootApplicationBanner)
                program_src = source_service_java_path / "program"
                if program_src.exists():
                    program_dest = new_module_java_path / "program"
                    if not program_dest.exists():
                        self._copy_folder(program_src, program_dest)
                    else:
                        for item in program_src.iterdir():
                            dest = program_dest / item.name
                            if not dest.exists():
                                if item.is_file():
                                    self._copy_file(item, dest)
                                elif item.is_dir():
                                    self._copy_folder(item, dest)

                # Copy main-service infrastructure folders (servlet, restapi, scheduler, etc.)
                for infra_folder in self.MAIN_SERVICE_INFRA_FOLDERS:
                    infra_src = source_service_java_path / infra_folder
                    if infra_src.exists():
                        infra_dest = new_module_java_path / infra_folder
                        if not infra_dest.exists():
                            self._copy_folder(infra_src, infra_dest)
                        else:
                            for item in infra_src.iterdir():
                                dest = infra_dest / item.name
                                if not dest.exists():
                                    if item.is_file():
                                        self._copy_file(item, dest)
                                    elif item.is_dir():
                                        self._copy_folder(item, dest)

        # Copy resources and webapp folders from the original service module
        source_service_module = (
            self.project_path
            / f"{self.project_name}{POM_SUFFIX}"
            / f"{self.project_name}-service"
        )
        for folder_name in ("src/main/resources", "src/main/webapp"):
            source_folder = source_service_module / folder_name
            if source_folder.exists():
                dest_folder = module_path / folder_name
                if not dest_folder.exists():
                    dest_folder.parent.mkdir(parents=True, exist_ok=True)
                    self._copy_folder(source_folder, dest_folder)

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="war",
            dependencies=all_jar_modules,
        )

        return artifact_id

    def _copy_unextracted_project(self, all_placed_classes: set[str], all_jar_modules: list[str], extraction_path: Path) -> str | None:
        """Create an unextracted module containing all files not assigned to any domain or shared project.

        Skips files in folders already handled by shared-dao, shared-common, shared-vo, or main-service.
        Returns None if no files need to be in the unextracted module.
        """
        artifact_id = f"{self.project_name}-unextracted"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        files_copied = False

        # Folders already handled by other modules — skip these entirely
        handled_folders = {"common", "core", "message", "program", "servlet", "restapi",
                          "scheduler", "filters", "startup"}

        for sub_module in ("entities", "service"):
            for lib_name in self.library_names:
                source_java_path = (
                    self.project_path
                    / f"{self.project_name}{POM_SUFFIX}"
                    / f"{self.project_name}-{sub_module}"
                    / JAVA_SOURCE_PATH
                    / lib_name
                )

                if not source_java_path.exists():
                    continue

                new_module_java_path = module_path / JAVA_SOURCE_PATH / lib_name
                new_module_java_path.mkdir(parents=True, exist_ok=True)

                for item in source_java_path.rglob("*"):
                    if not item.is_file():
                        continue

                    relative = item.relative_to(source_java_path)
                    rel_parts = [p.lower() for p in relative.parts]

                    # Skip files in handled infrastructure folders
                    if rel_parts and rel_parts[0] in handled_folders:
                        continue
                    # Skip common1, common2, etc. (starts with "common")
                    if rel_parts and rel_parts[0].startswith("common"):
                        continue
                    # Skip dao/dbo folders (exact folder name match)
                    if any(part == "dao" or part == "dbo" for part in rel_parts):
                        continue
                    # Skip screen/support folders
                    if "screen" in str(relative).lower() and "support" in str(relative).lower():
                        continue

                    # Skip if the top-level folder was placed in a domain module
                    if rel_parts and (rel_parts[0] in all_placed_classes or rel_parts[0].upper() in all_placed_classes):
                        continue

                    class_name = item.stem
                    class_path = str(relative.with_suffix("")).replace("\\", "/").replace("/", ".")

                    # Skip if placed in a domain module
                    if class_name in all_placed_classes or class_path in all_placed_classes:
                        continue
                    if class_name in self.MAIN_SERVICE_ONLY_PATTERNS:
                        continue

                    dest = new_module_java_path / relative
                    if not dest.exists():
                        dest.parent.mkdir(parents=True, exist_ok=True)
                        self._copy_file(item, dest)
                        files_copied = True

        # If no files were copied, remove the empty directory and return None
        if not files_copied:
            shutil.rmtree(module_path, ignore_errors=True)
            logger.info("No unextracted files found, skipping unextracted module.")
            return None

        # Copy resources from entities
        for sub_module in ("entities",):
            source_resources = (
                self.project_path
                / f"{self.project_name}{POM_SUFFIX}"
                / f"{self.project_name}-{sub_module}"
                / "src/main/resources"
            )
            if source_resources.exists():
                dest_resources = module_path / "src/main/resources"
                if not dest_resources.exists():
                    dest_resources.parent.mkdir(parents=True, exist_ok=True)
                    self._copy_folder(source_resources, dest_resources)

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[f"{self.project_name}-shared-dao", f"{self.project_name}-shared-common", f"{self.project_name}-shared-vo"],
            source_module="service",
        )

        return artifact_id

    def _add_dependency_to_pom(self, pom_path: Path, artifact_id: str) -> None:
        """Add a dependency entry to an existing POM file.

        Args:
            pom_path: Path to the pom.xml file.
            artifact_id: The artifactId to add as a dependency.
        """
        ns = "http://maven.apache.org/POM/4.0.0"
        ET.register_namespace("", ns)

        tree = ET.parse(pom_path)
        root = tree.getroot()

        deps_elem = root.find(f"{{{ns}}}dependencies")
        if deps_elem is None:
            deps_elem = ET.SubElement(root, "dependencies")

        dep_elem = ET.SubElement(deps_elem, "dependency")
        ET.SubElement(dep_elem, "groupId").text = "${project.groupId}"
        ET.SubElement(dep_elem, "artifactId").text = artifact_id
        ET.SubElement(dep_elem, "version").text = "${project.version}"

        ET.indent(tree, "\t")
        tree.write(pom_path, xml_declaration=True, encoding="UTF-8")

    def _cleanup_empty_library_dirs(self, extraction_path: Path) -> None:
        """Remove empty library directories from all generated modules.

        For each module in the extraction path, checks each library path directory
        (e.g., com/company/natural/) under src/main/java/. If a library directory
        contains no files (recursively), it gets deleted.
        """
        for module_dir in extraction_path.iterdir():
            if not module_dir.is_dir():
                continue
            java_base = module_dir / JAVA_SOURCE_PATH
            if not java_base.exists():
                continue
            for lib_name in self.library_names:
                lib_dir = java_base / lib_name
                if lib_dir.exists():
                    # Check if any files exist recursively
                    has_files = any(lib_dir.rglob("*") and f.is_file() for f in lib_dir.rglob("*"))
                    if not has_files:
                        shutil.rmtree(lib_dir)
                        logger.info(f"Removed empty library directory: {lib_dir.relative_to(extraction_path)}")
