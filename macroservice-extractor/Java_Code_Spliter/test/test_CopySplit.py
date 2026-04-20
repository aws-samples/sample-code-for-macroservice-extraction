from pathlib import Path
import shutil
from Spliter.SymbolicCopySpliter import SymbolicCopySpliter
from dataClass.ProjectConfig import ProjectConfig


def test___copy_general_files():
    project_config: ProjectConfig = ProjectConfig(
        workspace_path = Path(''), 
        dependencies_bluage_path = Path(''), 
        project_name = 'test', 
        project_path = Path('./Java_Code_Spliter/test/ressources/'),
        project_library_name = '',
        sub_project_list = ['entities'],
        runtime_included =  dict())
    copy_spliter : SymbolicCopySpliter = SymbolicCopySpliter(project_config.workspace_path, project_config.dependencies_bluage_path,project_config.project_name,project_config.project_path,project_config.project_library_name, project_config.sub_project_list, True ,project_config.runtime_included) 
    test_path = Path('./Java_Code_Spliter/test/results/test_copy_split')
    if test_path.exists():
        shutil.rmtree(test_path)
    copy_spliter._CopySpliter__create_new_project(test_path)
    copy_spliter._CopySpliter__copy_general_files(test_path, project_config.project_path /  f"{project_config.project_name}-pom")
    here = Path(".")
    assert(test_path / "test-entities/src/main/resources").exists()
    assert not (test_path / "test-service").exists()
    assert (test_path / "pom.xml" ).exists()

    if test_path.exists():
        shutil.rmtree(test_path)

