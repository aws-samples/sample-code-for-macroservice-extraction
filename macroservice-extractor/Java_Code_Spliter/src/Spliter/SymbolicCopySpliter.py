from pathlib import Path
import shutil

from Spliter.BaseCopySpliter import BaseCopySpliter
from utils.Constants import WEB_FILE_EXTENSIONS, COPY_FILE_EXTENSIONS
from utils.Enums import SubProjects
from utils.SymbolicLink import copy_with_symlinks

class SymbolicCopySpliter(BaseCopySpliter):

    def __init__(self, workspace_path: Path, csv_path: Path, project_name: str, project_path: Path, groovies_path: Path, library_name: str, modules: set[str] = {SubProjects.ENTITIES.value, SubProjects.SERVICE.value}, to_split_screen: bool = False, runtime_included_dict: dict[str,set[str]] = dict(), daos: set[str] = set()):
        super().__init__(workspace_path, csv_path, project_name, project_path, groovies_path, library_name, modules, to_split_screen, runtime_included_dict, daos)

    def _copy_file(self, source: Path, destination: Path) -> None:
        destination.symlink_to(source)
    
    def _copy_folder(self, source: Path, destination: Path) -> None:
        copy_with_symlinks(source, destination)
    
    def _copy_web_file(self, source: Path, destination: Path) -> None:
        if source.is_dir():
            shutil.copytree(source, destination)
        elif source.suffix.lower() in WEB_FILE_EXTENSIONS:
            shutil.copy2(source, destination)
        else:
            destination.symlink_to(source)
    
    def _copy_general_file(self, source: Path, destination: Path) -> None:
        if source.suffix.lower() in COPY_FILE_EXTENSIONS:
            shutil.copy2(source, destination)
        else:
            destination.symlink_to(source)