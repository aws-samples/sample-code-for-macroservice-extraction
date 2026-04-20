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
    # NOTE: SpringBootLauncher is NOT here because program classes import it — it goes to shared-vo
    MAIN_SERVICE_ONLY_PATTERNS: set[str] = {"RegisterDAO", "DataVerificationHelper", "EntityUtilsWrapper", "LDAReader"}

    def __init__(self, workspace_path: Path, csv_path: Path, project_name: str,
                 project_path: Path, groovies_path: Path, library_name: str,
                 domain_csv_path: Path,
                 modules: set[str] = {SubProjects.ENTITIES.value, SubProjects.SERVICE.value},
                 to_split_screen: bool = False,
                 runtime_included_dict: dict[str, set[str]] = dict(),
                 daos: set[str] = set()):
        super().__init__(workspace_path, csv_path, project_name, project_path,
                         groovies_path, library_name, modules, to_split_screen,
                         runtime_included_dict, daos)
        self.domain_csv_path = domain_csv_path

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
            domain_splits[domain_name] = split

        # 3. Detect cross-domain shared classes
        shared_entity_classes, shared_service_classes = self._detect_shared_classes(domain_splits)

        # 4. Create extraction directory
        new_project_path.mkdir(parents=True, exist_ok=True)

        # 5. Build module names in build order
        sorted_domains = sorted(domain_splits.keys())

        all_module_names: list[str] = []
        shared_dao_name = f"{self.project_name}-shared-dao"
        shared_vo_name = f"{self.project_name}-shared-vo"
        main_service_name = f"{self.project_name}-main-service"

        all_module_names.append(shared_dao_name)
        all_module_names.append(shared_vo_name)
        for domain in sorted_domains:
            all_module_names.append(f"{self.project_name}-{domain}-entities")
        for domain in sorted_domains:
            all_module_names.append(f"{self.project_name}-{domain}-service")
        all_module_names.append(main_service_name)

        # 6. Copy shared DAO project
        logger.info("Copying shared DAO project...")
        self._copy_shared_dao_project(shared_entity_classes, new_project_path)

        # 7. Copy shared VO project
        logger.info("Copying shared VO project...")
        self._copy_shared_vo_project(shared_service_classes, new_project_path)

        # 8. Copy per-domain entity and service projects
        for domain in sorted_domains:
            logger.info(f"Copying domain entity project for '{domain}'...")
            self._copy_domain_entity_project(domain, domain_splits[domain], new_project_path)
            logger.info(f"Copying domain service project for '{domain}'...")
            self._copy_domain_service_project(domain, domain_splits[domain], new_project_path)

        # 9. Collect all JAR module names
        all_jar_modules: list[str] = [shared_dao_name, shared_vo_name]
        for domain in sorted_domains:
            all_jar_modules.append(f"{self.project_name}-{domain}-entities")
        for domain in sorted_domains:
            all_jar_modules.append(f"{self.project_name}-{domain}-service")

        # 10. Copy main service project
        logger.info("Copying main service project...")
        self._copy_main_service_project(all_jar_modules, new_project_path, shared_service_classes)

        # 10b. Copy web module as-is (not split, just a full copy)
        web_module_name = f"{self.project_name}-web"
        web_source = self.project_path / f"{self.project_name}{POM_SUFFIX}" / web_module_name
        if web_source.exists():
            logger.info("Copying web module...")
            web_dest = new_project_path / web_module_name
            self._copy_folder(web_source, web_dest)
            all_module_names.append(web_module_name)
        else:
            logger.warning(f"Web module not found at {web_source}, skipping.")

        # 11. Generate parent POM
        logger.info("Generating parent POM...")
        self._generate_parent_pom(new_project_path, all_module_names)

        # 12. Collect all DAOs across domains
        all_daos: set[str] = set()
        for split in domain_splits.values():
            all_daos.update(split.DAOs)

        # Return result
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

    def _parse_domain_csv(self) -> dict[str, list[str]]:
        """Parse the domain CSV file into a mapping of domain name to program names.

        The CSV format uses groups separated by blank lines. Each group starts
        with a domain identifier line, followed by program names (one per line).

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

        # Split into groups by blank lines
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

        domain_map: dict[str, list[str]] = {}
        for group in groups:
            domain_name = group[0]
            programs = group[1:]
            if not programs:
                logger.warning(f"Domain '{domain_name}' has no programs, skipping.")
                continue
            domain_map[domain_name] = programs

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
        """Create a domain entity project with resolved entity dependencies.

        Args:
            domain: The functional domain name.
            split: The Split object containing resolved dependencies for this domain.
            extraction_path: Root extraction directory.

        Returns:
            The artifact_id (module directory name) for this project.
        """
        artifact_id = f"{self.project_name}-{domain}-entities"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        new_module_java_path = module_path / JAVA_SOURCE_PATH / self.library_name
        new_module_java_path.mkdir(parents=True, exist_ok=True)

        source_entities_java_path = (
            self.project_path
            / f"{self.project_name}{POM_SUFFIX}"
            / f"{self.project_name}-entities"
            / JAVA_SOURCE_PATH
            / self.library_name
        )

        self._copy_java(
            split.program_dependencies["entities"],
            new_module_java_path,
            source_entities_java_path,
        )

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[f"{self.project_name}-shared-dao"],
            source_module="entities",
        )

        return artifact_id

    def _copy_domain_service_project(self, domain: str, split: Split, extraction_path: Path) -> str:
        """Create a domain service project with resolved service dependencies.

        Args:
            domain: The functional domain name.
            split: The Split object containing resolved dependencies for this domain.
            extraction_path: Root extraction directory.

        Returns:
            The artifact_id (module directory name) for this project.
        """
        artifact_id = f"{self.project_name}-{domain}-service"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        new_module_java_path = module_path / JAVA_SOURCE_PATH / self.library_name
        new_module_java_path.mkdir(parents=True, exist_ok=True)

        source_service_java_path = (
            self.project_path
            / f"{self.project_name}{POM_SUFFIX}"
            / f"{self.project_name}-service"
            / JAVA_SOURCE_PATH
            / self.library_name
        )

        self._copy_java(
            split.program_dependencies["service"],
            new_module_java_path,
            source_service_java_path,
        )

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[
                f"{self.project_name}-shared-vo",
                f"{self.project_name}-{domain}-entities",
            ],
        )

        return artifact_id

    def _copy_shared_dao_project(self, shared_entity_classes: set[str], extraction_path: Path) -> str:
        """Create the shared DAO project with DAO and cross-domain shared entity classes.

        Args:
            shared_entity_classes: Set of class paths for DAO + cross-domain shared entities.
            extraction_path: Root extraction directory.

        Returns:
            The artifact_id (module directory name) for this project.
        """
        artifact_id = f"{self.project_name}-shared-dao"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        new_module_java_path = module_path / JAVA_SOURCE_PATH / self.library_name
        new_module_java_path.mkdir(parents=True, exist_ok=True)

        source_entities_java_path = (
            self.project_path
            / f"{self.project_name}{POM_SUFFIX}"
            / f"{self.project_name}-entities"
            / JAVA_SOURCE_PATH
            / self.library_name
        )

        self._copy_java(
            shared_entity_classes,
            new_module_java_path,
            source_entities_java_path,
        )

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="jar",
            dependencies=[],
            source_module="entities",
        )

        return artifact_id

    def _copy_shared_vo_project(self, shared_service_classes: set[str], extraction_path: Path) -> str:
        """Create the shared VO project with cross-domain shared service classes.

        Args:
            shared_service_classes: Set of class paths for shared service classes.
            extraction_path: Root extraction directory.

        Returns:
            The artifact_id (module directory name) for this project.
        """
        artifact_id = f"{self.project_name}-shared-vo"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        new_module_java_path = module_path / JAVA_SOURCE_PATH / self.library_name
        new_module_java_path.mkdir(parents=True, exist_ok=True)

        source_service_java_path = (
            self.project_path
            / f"{self.project_name}{POM_SUFFIX}"
            / f"{self.project_name}-service"
            / JAVA_SOURCE_PATH
            / self.library_name
        )

        self._copy_java(
            shared_service_classes - self.MAIN_SERVICE_ONLY_PATTERNS,
            new_module_java_path,
            source_service_java_path,
        )

        # Also copy program/utils/ directory if it exists — contains utility classes
        # like SpringBootApplicationBanner that SpringBootLauncher depends on
        program_utils_src = source_service_java_path / "program" / "utils"
        if program_utils_src.exists():
            program_utils_dest = new_module_java_path / "program" / "utils"
            program_utils_dest.mkdir(parents=True, exist_ok=True)
            for item in program_utils_src.iterdir():
                dest = program_utils_dest / item.name
                if not dest.exists():
                    if item.is_file():
                        self._copy_file(item, dest)
                    elif item.is_dir():
                        self._copy_folder(item, dest)

        # Also copy core/helper/ directory if it exists — contains helper classes
        # that SpringBootLauncher depends on
        core_helper_src = source_service_java_path / "core" / "helper"
        if core_helper_src.exists():
            core_helper_dest = new_module_java_path / "core" / "helper"
            core_helper_dest.mkdir(parents=True, exist_ok=True)
            for item in core_helper_src.iterdir():
                dest = core_helper_dest / item.name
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
        )

        return artifact_id

    def _copy_main_service_project(self, all_jar_modules: list[str], extraction_path: Path,
                                     shared_service_classes: set[str] = set()) -> str:
        """Create the main service WAR project with SpringBoot definition files.

        Copies only files directly in the library_name directory of the service
        module source that are NOT already in shared projects. Files whose stem
        matches a shared service class are skipped (they live in shared-vo).

        Args:
            all_jar_modules: List of all JAR module artifact_ids this project depends on.
            extraction_path: Root extraction directory.
            shared_service_classes: Set of class names already in shared-vo (to skip).

        Returns:
            The artifact_id (module directory name) for this project.
        """
        artifact_id = f"{self.project_name}-main-service"
        module_path = extraction_path / artifact_id
        module_path.mkdir(parents=True, exist_ok=True)

        new_module_java_path = module_path / JAVA_SOURCE_PATH / self.library_name
        new_module_java_path.mkdir(parents=True, exist_ok=True)

        source_service_java_path = (
            self.project_path
            / f"{self.project_name}{POM_SUFFIX}"
            / f"{self.project_name}-service"
            / JAVA_SOURCE_PATH
            / self.library_name
        )

        # Copy only files directly in the library_name directory that aren't in shared projects
        if source_service_java_path.exists():
            for item in source_service_java_path.iterdir():
                if item.is_file():
                    # Skip files already placed in shared-vo
                    if item.stem in shared_service_classes:
                        continue
                    dest = new_module_java_path / item.name
                    self._copy_file(item, dest)

        # Copy only the maps/ subfolder from resources (BMS maps needed at runtime)
        # Do NOT copy the entire resources folder — it has Spring/datasource configs
        # that conflict when duplicated across modules
        source_service_module = (
            self.project_path
            / f"{self.project_name}{POM_SUFFIX}"
            / f"{self.project_name}-service"
        )
        maps_source = source_service_module / "src/main/resources/maps"
        if maps_source.exists():
            maps_dest = module_path / "src/main/resources/maps"
            maps_dest.parent.mkdir(parents=True, exist_ok=True)
            self._copy_folder(maps_source, maps_dest)

        self._generate_module_pom(
            module_path,
            artifact_id=artifact_id,
            packaging="war",
            dependencies=all_jar_modules,
        )

        return artifact_id
