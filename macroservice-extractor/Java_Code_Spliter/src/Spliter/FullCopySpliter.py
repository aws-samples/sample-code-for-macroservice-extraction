from pathlib import Path
import shutil

from Spliter.BaseCopySpliter import BaseCopySpliter
from utils.Enums import SubProjects

class FullCopySpliter(BaseCopySpliter):

    def __init__(self, workspace_path: Path, csv_path: Path, project_name: str, project_path: Path, groovies_path: Path, library_name: str, modules: set[str] = {SubProjects.ENTITIES.value, SubProjects.SERVICE.value}, to_split_screen: bool = False, runtime_included_dict: dict[str,set[str]] = dict(), daos: set[str] = set()):
        super().__init__(workspace_path, csv_path, project_name, project_path, groovies_path, library_name, modules, to_split_screen, runtime_included_dict, daos)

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