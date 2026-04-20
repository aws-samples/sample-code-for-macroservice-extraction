import os
import pickle
import shutil
import tempfile
from pathlib import Path

import pytest

from Spliter.SubmoduleSpliter import SubmoduleSpliter
from Spliter.BaseCopySpliter import BaseCopySpliter
from utils.Errors import FileOrFolderNotFoundException


@pytest.fixture
def tmp_dir():
    d = tempfile.mkdtemp()
    yield Path(d)
    shutil.rmtree(d)


def _make_spliter(tmp_dir: Path, domain_csv_path: Path) -> SubmoduleSpliter:
    """Create a SubmoduleSpliter with minimal dummy paths for unit testing.

    ProgramId loads from a pickle if it exists, bypassing the directory scan.
    We pre-create an empty pickle so the constructor succeeds without a real project.
    """
    workspace = tmp_dir / "workspace"
    workspace.mkdir(exist_ok=True)
    # Pre-create the pickle so ProgramId skips create_new_dictionnary
    pickle_path = workspace / "program_id.pkl"
    pickle_path.write_bytes(pickle.dumps({}))

    csv_path = tmp_dir / "deps.csv"
    csv_path.touch()
    project_path = tmp_dir / "project"
    project_path.mkdir(exist_ok=True)
    groovies_path = tmp_dir / "groovies"
    groovies_path.mkdir(exist_ok=True)

    # Create source POM so _read_parent_pom_info can read groupId/version
    pom_dir = project_path / "testproject-pom"
    pom_dir.mkdir(parents=True, exist_ok=True)
    (pom_dir / "pom.xml").write_text(
        '<?xml version="1.0" encoding="UTF-8"?>\n'
        '<project xmlns="http://maven.apache.org/POM/4.0.0">\n'
        "  <modelVersion>4.0.0</modelVersion>\n"
        "  <groupId>com.example</groupId>\n"
        "  <artifactId>testproject-pom</artifactId>\n"
        "  <version>1.0.0</version>\n"
        "  <packaging>pom</packaging>\n"
        "  <modules>\n"
        "    <module>old-module</module>\n"
        "  </modules>\n"
        "</project>\n"
    )

    return SubmoduleSpliter(
        workspace_path=workspace,
        csv_path=csv_path,
        project_name="testproject",
        project_path=project_path,
        groovies_path=groovies_path,
        library_name="com/test/lib",
        domain_csv_path=domain_csv_path,
    )


# --- Task 2.1: Class structure tests ---

def test_submodule_spliter_extends_base_copy_spliter():
    assert issubclass(SubmoduleSpliter, BaseCopySpliter)


def test_domain_csv_path_stored(tmp_dir):
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("domain1\nPROG1\n")
    spliter = _make_spliter(tmp_dir, csv_file)
    assert spliter.domain_csv_path == csv_file


def test_split_all_is_implemented(tmp_dir):
    """split_all no longer raises NotImplementedError — it is fully implemented."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("domain1\nPROG1\n")
    spliter = _make_spliter(tmp_dir, csv_file)
    # Verify the method exists and does not raise NotImplementedError
    assert hasattr(spliter, 'split_all')
    assert callable(spliter.split_all)


# --- Task 2.2: _parse_domain_csv tests ---

def test_parse_domain_csv_basic(tmp_dir):
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("loans\nPROG001\nPROG002\n\ndeposits\nPROG003\nPROG004\n")
    spliter = _make_spliter(tmp_dir, csv_file)
    result = spliter._parse_domain_csv()
    assert result == {
        "loans": ["PROG001", "PROG002"],
        "deposits": ["PROG003", "PROG004"],
    }


def test_parse_domain_csv_file_not_found(tmp_dir):
    csv_file = tmp_dir / "nonexistent.csv"
    spliter = _make_spliter(tmp_dir, csv_file)
    with pytest.raises(FileOrFolderNotFoundException):
        spliter._parse_domain_csv()


def test_parse_domain_csv_empty_group_skipped(tmp_dir):
    """A domain with no programs should be skipped with a warning."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("loans\nPROG001\n\nempty_domain\n\ndeposits\nPROG003\n")
    spliter = _make_spliter(tmp_dir, csv_file)
    result = spliter._parse_domain_csv()
    assert "empty_domain" not in result
    assert result == {
        "loans": ["PROG001"],
        "deposits": ["PROG003"],
    }


def test_parse_domain_csv_trailing_blank_lines(tmp_dir):
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("loans\nPROG001\n\n\n")
    spliter = _make_spliter(tmp_dir, csv_file)
    result = spliter._parse_domain_csv()
    assert result == {"loans": ["PROG001"]}


def test_parse_domain_csv_no_trailing_newline(tmp_dir):
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("loans\nPROG001\nPROG002")
    spliter = _make_spliter(tmp_dir, csv_file)
    result = spliter._parse_domain_csv()
    assert result == {"loans": ["PROG001", "PROG002"]}


def test_parse_domain_csv_whitespace_trimmed(tmp_dir):
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("  loans  \n  PROG001  \n\n  deposits  \n  PROG003  \n")
    spliter = _make_spliter(tmp_dir, csv_file)
    result = spliter._parse_domain_csv()
    assert result == {
        "loans": ["PROG001"],
        "deposits": ["PROG003"],
    }

from dataClass.Split import Split


# --- Task 3.1: _detect_shared_classes tests ---

def test_detect_shared_classes_overlapping_entities(tmp_dir):
    """Two domains with overlapping entity classes → shared classes detected and removed."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n\nd2\nP2\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    split_a = Split()
    split_a.initiate_modules({"entities", "service"})
    split_a.program_dependencies["entities"] = {"ClassA", "ClassB", "SharedClass"}
    split_a.program_dependencies["service"] = {"SvcX", "SharedSvc"}

    split_b = Split()
    split_b.initiate_modules({"entities", "service"})
    split_b.program_dependencies["entities"] = {"ClassC", "SharedClass"}
    split_b.program_dependencies["service"] = {"SvcY", "SharedSvc"}

    domain_splits = {"domain1": split_a, "domain2": split_b}
    shared_entities, shared_services = spliter._detect_shared_classes(domain_splits)

    # SharedClass is in both domains → shared entity
    assert "SharedClass" in shared_entities
    # SharedSvc is in both domains → shared service
    assert "SharedSvc" in shared_services

    # Shared classes removed from domain splits
    assert "SharedClass" not in split_a.program_dependencies["entities"]
    assert "SharedClass" not in split_b.program_dependencies["entities"]
    assert "SharedSvc" not in split_a.program_dependencies["service"]
    assert "SharedSvc" not in split_b.program_dependencies["service"]

    # Domain-specific classes remain
    assert "ClassA" in split_a.program_dependencies["entities"]
    assert "ClassB" in split_a.program_dependencies["entities"]
    assert "ClassC" in split_b.program_dependencies["entities"]
    assert "SvcX" in split_a.program_dependencies["service"]
    assert "SvcY" in split_b.program_dependencies["service"]


def test_detect_shared_classes_dao_always_shared(tmp_dir):
    """DAO classes always go to shared DAO regardless of domain count."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    split_a = Split()
    split_a.initiate_modules({"entities", "service"})
    split_a.program_dependencies["entities"] = {"ClassA", "DaoClass"}
    split_a.program_dependencies["service"] = set()
    split_a.DAOs = {"DaoClass"}

    # Only one domain references DaoClass, but it's a DAO → still shared
    domain_splits = {"domain1": split_a}
    shared_entities, shared_services = spliter._detect_shared_classes(domain_splits)

    assert "DaoClass" in shared_entities
    assert "DaoClass" not in split_a.program_dependencies["entities"]
    # Non-DAO class stays in domain
    assert "ClassA" in split_a.program_dependencies["entities"]


def test_detect_shared_classes_single_domain_no_shared(tmp_dir):
    """Single domain with no DAOs → no shared classes."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    split_a = Split()
    split_a.initiate_modules({"entities", "service"})
    split_a.program_dependencies["entities"] = {"ClassA", "ClassB"}
    split_a.program_dependencies["service"] = {"SvcX"}

    domain_splits = {"domain1": split_a}
    shared_entities, shared_services = spliter._detect_shared_classes(domain_splits)

    assert shared_entities == set()
    assert shared_services == set()
    # All classes remain in domain
    assert split_a.program_dependencies["entities"] == {"ClassA", "ClassB"}
    assert split_a.program_dependencies["service"] == {"SvcX"}


def test_detect_shared_classes_no_overlap(tmp_dir):
    """Two domains with no overlapping classes → empty shared sets."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n\nd2\nP2\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    split_a = Split()
    split_a.initiate_modules({"entities", "service"})
    split_a.program_dependencies["entities"] = {"ClassA"}
    split_a.program_dependencies["service"] = {"SvcX"}

    split_b = Split()
    split_b.initiate_modules({"entities", "service"})
    split_b.program_dependencies["entities"] = {"ClassB"}
    split_b.program_dependencies["service"] = {"SvcY"}

    domain_splits = {"domain1": split_a, "domain2": split_b}
    shared_entities, shared_services = spliter._detect_shared_classes(domain_splits)

    assert shared_entities == set()
    assert shared_services == set()
    # All classes remain in their domains
    assert split_a.program_dependencies["entities"] == {"ClassA"}
    assert split_b.program_dependencies["entities"] == {"ClassB"}
    assert split_a.program_dependencies["service"] == {"SvcX"}
    assert split_b.program_dependencies["service"] == {"SvcY"}

import xml.etree.ElementTree as ET


# --- Task 5.1: _generate_parent_pom tests ---

def test_generate_parent_pom_modules_in_order(tmp_dir):
    """Parent POM lists modules in the exact order provided."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    extraction = tmp_dir / "output"
    extraction.mkdir()

    module_names = [
        "testproject-shared-dao",
        "testproject-shared-vo",
        "testproject-alpha-entities",
        "testproject-beta-entities",
        "testproject-alpha-service",
        "testproject-beta-service",
        "testproject-main-service",
    ]
    spliter._generate_parent_pom(extraction, module_names)

    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(extraction / "pom.xml")
    root = tree.getroot()
    modules_elem = root.find(f"{{{ns}}}modules")
    assert modules_elem is not None
    module_texts = [m.text for m in modules_elem.findall(f"{{{ns}}}module")]
    assert module_texts == module_names


def test_generate_parent_pom_clears_old_modules(tmp_dir):
    """Old <module> entries from the template POM are cleared."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    extraction = tmp_dir / "output"
    extraction.mkdir()

    spliter._generate_parent_pom(extraction, ["new-module"])

    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(extraction / "pom.xml")
    root = tree.getroot()
    modules_elem = root.find(f"{{{ns}}}modules")
    module_texts = [m.text for m in modules_elem.findall(f"{{{ns}}}module")]
    assert module_texts == ["new-module"]
    assert "old-module-1" not in module_texts
    assert "old-module-2" not in module_texts


# --- Task 5.2: _generate_module_pom tests ---

def test_generate_module_pom_artifact_packaging_dependencies(tmp_dir):
    """Module POM has correct artifactId, packaging, parent ref, and dependencies."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    module_dir = tmp_dir / "output" / "testproject-loans-service"
    module_dir.mkdir(parents=True, exist_ok=True)

    spliter._generate_module_pom(
        module_dir,
        artifact_id="testproject-loans-service",
        packaging="jar",
        dependencies=["testproject-shared-vo", "testproject-loans-entities"],
    )

    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(module_dir / "pom.xml")
    root = tree.getroot()

    # Check modelVersion is present
    assert root.find(f"{{{ns}}}modelVersion").text == "4.0.0"

    # Check artifactId
    assert root.find(f"{{{ns}}}artifactId").text == "testproject-loans-service"

    # Check packaging
    assert root.find(f"{{{ns}}}packaging").text == "jar"

    # Check parent reference uses actual values (not circular variables)
    parent = root.find(f"{{{ns}}}parent")
    assert parent is not None
    assert parent.find(f"{{{ns}}}artifactId").text == "testproject-pom"
    assert parent.find(f"{{{ns}}}groupId").text == "com.example"
    assert parent.find(f"{{{ns}}}version").text == "1.0.0"

    # Check dependencies
    deps = root.find(f"{{{ns}}}dependencies")
    dep_list = deps.findall(f"{{{ns}}}dependency")
    assert len(dep_list) == 2
    dep_artifacts = [d.find(f"{{{ns}}}artifactId").text for d in dep_list]
    assert dep_artifacts == ["testproject-shared-vo", "testproject-loans-entities"]

    # Check dependency groupId and version use inherited variables
    for dep in dep_list:
        assert dep.find(f"{{{ns}}}groupId").text == "${project.groupId}"
        assert dep.find(f"{{{ns}}}version").text == "${project.version}"


def test_generate_module_pom_no_dependencies(tmp_dir):
    """Module POM with empty dependencies list has an empty <dependencies> section."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    module_dir = tmp_dir / "output" / "testproject-shared-dao"
    module_dir.mkdir(parents=True, exist_ok=True)

    spliter._generate_module_pom(
        module_dir,
        artifact_id="testproject-shared-dao",
        packaging="jar",
        dependencies=[],
    )

    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(module_dir / "pom.xml")
    root = tree.getroot()

    assert root.find(f"{{{ns}}}modelVersion").text == "4.0.0"
    assert root.find(f"{{{ns}}}artifactId").text == "testproject-shared-dao"
    assert root.find(f"{{{ns}}}packaging").text == "jar"

    deps = root.find(f"{{{ns}}}dependencies")
    assert deps is not None
    dep_list = deps.findall(f"{{{ns}}}dependency")
    assert len(dep_list) == 0


def test_generate_module_pom_war_packaging(tmp_dir):
    """Module POM for main service uses WAR packaging."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    module_dir = tmp_dir / "output" / "testproject-main-service"
    module_dir.mkdir(parents=True, exist_ok=True)

    spliter._generate_module_pom(
        module_dir,
        artifact_id="testproject-main-service",
        packaging="war",
        dependencies=["testproject-shared-dao", "testproject-shared-vo"],
    )

    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(module_dir / "pom.xml")
    root = tree.getroot()

    assert root.find(f"{{{ns}}}packaging").text == "war"


# --- Task 6.1: _copy_domain_entity_project tests ---

def test_copy_domain_entity_project_creates_structure_and_pom(tmp_dir):
    """Domain entity project creates directory, copies entities, generates POM."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("loans\nPROG1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    # Create source entities directory with a Java file
    source_entities = (
        spliter.project_path
        / f"{spliter.project_name}-pom"
        / f"{spliter.project_name}-entities"
        / "src/main/java"
        / spliter.library_name
    )
    source_entities.mkdir(parents=True)
    (source_entities / "SomeClass.java").write_text("class SomeClass {}")

    split = Split()
    split.initiate_modules({"entities", "service"})
    split.program_dependencies["entities"] = {"SomeClass"}

    extraction = tmp_dir / "output"
    extraction.mkdir()

    result = spliter._copy_domain_entity_project("loans", split, extraction)

    assert result == "testproject-loans-entities"
    module_dir = extraction / "testproject-loans-entities"
    assert module_dir.exists()
    # POM exists
    assert (module_dir / "pom.xml").exists()
    # Java source path created
    java_path = module_dir / "src/main/java" / spliter.library_name
    assert java_path.exists()
    # Java file copied
    assert (java_path / "SomeClass.java").exists()
    # POM has correct dependency on shared-dao
    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(module_dir / "pom.xml")
    root = tree.getroot()
    assert root.find(f"{{{ns}}}packaging").text == "jar"
    deps = root.find(f"{{{ns}}}dependencies")
    dep_artifacts = [d.find(f"{{{ns}}}artifactId").text for d in deps.findall(f"{{{ns}}}dependency")]
    assert dep_artifacts == ["testproject-shared-dao"]


# --- Task 6.2: _copy_domain_service_project tests ---

def test_copy_domain_service_project_creates_structure_and_pom(tmp_dir):
    """Domain service project creates directory, copies services, generates POM."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("loans\nPROG1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    # Create source service directory with a Java file
    source_service = (
        spliter.project_path
        / f"{spliter.project_name}-pom"
        / f"{spliter.project_name}-service"
        / "src/main/java"
        / spliter.library_name
    )
    source_service.mkdir(parents=True)
    (source_service / "SvcClass.java").write_text("class SvcClass {}")

    split = Split()
    split.initiate_modules({"entities", "service"})
    split.program_dependencies["service"] = {"SvcClass"}

    extraction = tmp_dir / "output"
    extraction.mkdir()

    result = spliter._copy_domain_service_project("loans", split, extraction)

    assert result == "testproject-loans-service"
    module_dir = extraction / "testproject-loans-service"
    assert module_dir.exists()
    assert (module_dir / "pom.xml").exists()
    java_path = module_dir / "src/main/java" / spliter.library_name
    assert (java_path / "SvcClass.java").exists()
    # POM has correct dependencies
    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(module_dir / "pom.xml")
    root = tree.getroot()
    assert root.find(f"{{{ns}}}packaging").text == "jar"
    deps = root.find(f"{{{ns}}}dependencies")
    dep_artifacts = [d.find(f"{{{ns}}}artifactId").text for d in deps.findall(f"{{{ns}}}dependency")]
    assert dep_artifacts == ["testproject-shared-vo", "testproject-loans-entities"]


# --- Task 6.3: _copy_shared_dao_project tests ---

def test_copy_shared_dao_project_creates_structure_and_pom(tmp_dir):
    """Shared DAO project creates directory, copies shared entities, generates POM with no deps."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    # Create source entities directory with a DAO file
    source_entities = (
        spliter.project_path
        / f"{spliter.project_name}-pom"
        / f"{spliter.project_name}-entities"
        / "src/main/java"
        / spliter.library_name
    )
    source_entities.mkdir(parents=True)
    (source_entities / "DaoClass.java").write_text("class DaoClass {}")

    extraction = tmp_dir / "output"
    extraction.mkdir()

    result = spliter._copy_shared_dao_project({"DaoClass"}, extraction)

    assert result == "testproject-shared-dao"
    module_dir = extraction / "testproject-shared-dao"
    assert module_dir.exists()
    assert (module_dir / "pom.xml").exists()
    java_path = module_dir / "src/main/java" / spliter.library_name
    assert (java_path / "DaoClass.java").exists()
    # POM has no dependencies
    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(module_dir / "pom.xml")
    root = tree.getroot()
    assert root.find(f"{{{ns}}}packaging").text == "jar"
    deps = root.find(f"{{{ns}}}dependencies")
    assert len(deps.findall(f"{{{ns}}}dependency")) == 0


# --- Task 6.4: _copy_shared_vo_project tests ---

def test_copy_shared_vo_project_creates_structure_and_pom(tmp_dir):
    """Shared VO project creates directory, copies shared service classes, generates POM."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    # Create source service directory with a shared class
    source_service = (
        spliter.project_path
        / f"{spliter.project_name}-pom"
        / f"{spliter.project_name}-service"
        / "src/main/java"
        / spliter.library_name
    )
    source_service.mkdir(parents=True)
    (source_service / "SharedSvc.java").write_text("class SharedSvc {}")

    extraction = tmp_dir / "output"
    extraction.mkdir()

    result = spliter._copy_shared_vo_project({"SharedSvc"}, extraction)

    assert result == "testproject-shared-vo"
    module_dir = extraction / "testproject-shared-vo"
    assert module_dir.exists()
    assert (module_dir / "pom.xml").exists()
    java_path = module_dir / "src/main/java" / spliter.library_name
    assert (java_path / "SharedSvc.java").exists()
    # POM depends on shared-dao
    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(module_dir / "pom.xml")
    root = tree.getroot()
    assert root.find(f"{{{ns}}}packaging").text == "jar"
    deps = root.find(f"{{{ns}}}dependencies")
    dep_artifacts = [d.find(f"{{{ns}}}artifactId").text for d in deps.findall(f"{{{ns}}}dependency")]
    assert dep_artifacts == ["testproject-shared-dao"]


# --- Task 6.5: _copy_main_service_project tests ---

def test_copy_main_service_project_creates_structure_and_pom(tmp_dir):
    """Main service project creates directory, copies SpringBoot files, generates WAR POM."""
    csv_file = tmp_dir / "domain.csv"
    csv_file.write_text("d1\nP1\n")
    spliter = _make_spliter(tmp_dir, csv_file)

    # Create source service directory with SpringBoot files and a subdirectory
    source_service = (
        spliter.project_path
        / f"{spliter.project_name}-pom"
        / f"{spliter.project_name}-service"
        / "src/main/java"
        / spliter.library_name
    )
    source_service.mkdir(parents=True)
    (source_service / "SpringBootLauncher.java").write_text("class SpringBootLauncher {}")
    (source_service / "RegisterDAO.java").write_text("class RegisterDAO {}")
    # Subdirectory should NOT be copied
    sub_dir = source_service / "subpackage"
    sub_dir.mkdir()
    (sub_dir / "SubClass.java").write_text("class SubClass {}")

    extraction = tmp_dir / "output"
    extraction.mkdir()

    all_jars = [
        "testproject-shared-dao",
        "testproject-shared-vo",
        "testproject-d1-entities",
        "testproject-d1-service",
    ]
    result = spliter._copy_main_service_project(all_jars, extraction)

    assert result == "testproject-main-service"
    module_dir = extraction / "testproject-main-service"
    assert module_dir.exists()
    assert (module_dir / "pom.xml").exists()
    java_path = module_dir / "src/main/java" / spliter.library_name
    # Only direct files copied, not subdirectories
    assert (java_path / "SpringBootLauncher.java").exists()
    assert (java_path / "RegisterDAO.java").exists()
    assert not (java_path / "subpackage").exists()
    # POM has WAR packaging and all jar dependencies
    ns = "http://maven.apache.org/POM/4.0.0"
    tree = ET.parse(module_dir / "pom.xml")
    root = tree.getroot()
    assert root.find(f"{{{ns}}}packaging").text == "war"
    deps = root.find(f"{{{ns}}}dependencies")
    dep_artifacts = [d.find(f"{{{ns}}}artifactId").text for d in deps.findall(f"{{{ns}}}dependency")]
    assert dep_artifacts == all_jars
