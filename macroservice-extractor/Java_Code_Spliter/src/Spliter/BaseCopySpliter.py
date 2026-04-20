import os
from pathlib import Path
import shutil
from typing import Optional

from Spliter.Spliter import Spliter
from dataClass.Split import Split
from utils.Enums import SubProjects
from utils.Errors import FileOrFolderNotFoundException
from utils.Logger import get_logger
from utils.Constants import ANGULAR_MAPS_PATH, JAVA_SOURCE_PATH, MAIN_SOURCE_PATH, POM_SUFFIX, WEB_SUFFIX, MODULE_SEPARATOR, PROGRAM_PATH, REGISTER_DAO_PATTERN, STARTUP_PATTERN, JAVA_EXTENSION
from utils.ImportPathParser import ImportPathParser
from abc import abstractmethod

logger = get_logger("Java Code Spliter")

class BaseCopySpliter(Spliter):

    general_folder : set[str] = {"resources","webapp"}
    general_files : set[str] = {"pom.xml"}
    general_modules : set[str] = {"tools"}
    general_java_files : set[str] = {"DataVerificationHelper", "EntityUtilsWrapper", "LDAReader", "SpringBootLauncher" }
    general_web_files : set[str] = {"mapComponents.ts", "commonMap", "utility"}
    needed_modules : list[str] = []

    project_name : str
    def __init__(self, workspace_path: Path, csv_path: Path, project_name: str, project_path: Path, groovies_path: Path, library_name: str, modules: set[str] = {SubProjects.ENTITIES.value, SubProjects.SERVICE.value}, to_split_screen: bool = False, runtime_included_dict: dict[str,set[str]] = dict(), daos: set[str] = set()):
        super().__init__(workspace_path, csv_path, project_name, project_path, groovies_path, library_name, modules, to_split_screen, runtime_included_dict, daos)   
        self.path_parser = ImportPathParser()
        self.update_project_config(project_name, modules)

    @abstractmethod
    def _copy_file(self, source: Path, destination: Path) -> None:
        pass
    
    @abstractmethod
    def _copy_folder(self, source: Path, destination: Path) -> None:
        pass
    
    @abstractmethod
    def _copy_web_file(self, source: Path, destination: Path) -> None:
        pass
    
    @abstractmethod
    def _copy_general_file(self, source: Path, destination: Path) -> None:
        pass

    def update_project_config(self, project_name : str, modules : set[str] )    :
        self.project_name = project_name
        #Update general module with project name
        new_general_modules : set = set()
        for module in self.general_modules :
            new_general_modules.add(project_name + MODULE_SEPARATOR + module)
        self.general_modules = new_general_modules

        self.needed_modules = []
        for module in modules:
            self.needed_modules.append(project_name + MODULE_SEPARATOR + module)

    def split_all(self, modules: set[str], programs: set[str], new_project_path : Path, skip_dependencies : bool = False  ,  common_programs: set[str] = set() ):
        
        split : Split = self._load_dependencies(programs, skip_dependencies, common_programs)

        new_pom_project_path = new_project_path / f"{self.project_name}{POM_SUFFIX}"
        pom_project_path = self.project_path / f"{self.project_name}{POM_SUFFIX}"
        logger.info("Creating New folder.")
        self._create_new_project(new_pom_project_path)
        logger.info("Copying basic files.")
        self._copy_general_files(new_pom_project_path, pom_project_path)

        for module in modules :
            logger.info(f"Starting copy split on {self.project_name}-{module}...")
            module_path: Path = self.project_path / f"{self.project_name}{POM_SUFFIX}/{self.project_name}{MODULE_SEPARATOR}{module}/{JAVA_SOURCE_PATH}/{self.library_name}"
            new_module_path: Path  = new_project_path / f"{self.project_name}{POM_SUFFIX}/{self.project_name}{MODULE_SEPARATOR}{module}/{JAVA_SOURCE_PATH}/{self.library_name}"
            self._copy_java(split.program_dependencies[module], new_module_path, module_path )
            if module in self.runtime_included_dict :
                self._copy_general_java(new_module_path, module_path, split, self.runtime_included_dict[module])

        if  self.to_split_screen :
            logger.info(f"Starting copy split on {self.project_name}-web...")
            module_path: Path = self.project_path / f"{self.project_name}{POM_SUFFIX}/{self.project_name}{WEB_SUFFIX}/"
            new_module_path: Path  = new_project_path / f"{self.project_name}{POM_SUFFIX}/{self.project_name}{WEB_SUFFIX}/"
            if not module_path.exists():
                logger.error(f"Process was not able to extract web module. {module_path.as_posix()} does not exits. ")
                return
            self._copy_web_files(module_path, new_module_path, split.web_dependencies )
        else :
            logger.info(f"{self.project_name}-web was skip and remove from the Pom.")    
            self._remove_web_from_pom(new_project_path)

    def _create_new_project(self, new_project_path : Path) -> bool:
        if new_project_path.exists():
            logger.error(f"Folder {new_project_path.as_posix()} already exists, please make sure to choose an non existant folder to create your split.")
            return False

        new_project_path.mkdir(parents=True)
        return True

    def _copy_general_files(self, new_project_path : Path, project_path: Path ):
        if not  project_path.exists():
            raise FileOrFolderNotFoundException(project_path.as_posix())
        for file_folder in project_path.iterdir():
            if file_folder.is_dir():
                if file_folder.name in self.general_modules or file_folder.name in self.general_folder:
                    self._copy_folder(file_folder, new_project_path / file_folder.name)
                elif file_folder.name in self.needed_modules:
                    module_path : Path = new_project_path / file_folder.name
                    main_module_path : Path = module_path / MAIN_SOURCE_PATH
                    if not main_module_path.exists():
                        main_module_path.mkdir(parents=True)
                    self._copy_general_files(module_path, project_path / file_folder.name )
                    self._copy_general_files(main_module_path, project_path / file_folder.name / MAIN_SOURCE_PATH)
            else :
                if file_folder.name in self.general_files:
                    shutil.copy2(file_folder, new_project_path / file_folder.name)

    def _copy_web_files(self, module_path : Path, new_module_path: Path, web_list : set[str]):
        if new_module_path.exists():
            logger.error(f"Folder {new_module_path.as_posix()} already exists, please make sure to choose an non existant folder to create your split.")
            return False
        
        modules_module_path = module_path / ANGULAR_MAPS_PATH
        new_modules_module_path = new_module_path / ANGULAR_MAPS_PATH

        new_modules_module_path.mkdir(parents=True,exist_ok=True)
        for folder in modules_module_path.iterdir():
            if folder.is_dir():
                if folder.name  in web_list or folder.name in self.general_web_files:
                    for file in folder.iterdir():
                        new_file = new_modules_module_path/folder.name/file.name
                        new_file.parent.mkdir(parents=True, exist_ok=True)
                        self._copy_web_file(file, new_file)
            else  :
                if folder.name  in web_list or folder.name in self.general_web_files:
                    dest_item = new_modules_module_path/folder.name
                    self._copy_web_file(folder, dest_item)

        self.copy_folder_except(module_path, new_module_path, ANGULAR_MAPS_PATH)

    def copy_folder_except(self, source_path : Path, destination_path: Path, exclude_folder : str):
        for path in source_path.rglob('*'):
            relative_path = path.relative_to(source_path)
            if exclude_folder in relative_path.absolute().as_posix():
                continue
            
            dest_item = destination_path / relative_path
            if path.is_dir():
                dest_item.mkdir(parents=True, exist_ok=True)
            else:
                dest_item.parent.mkdir(parents=True, exist_ok=True)
                self._copy_general_file(path, dest_item)

    def _copy_java(self, program_dependencies : set[str], new_project_path : Path, project_path: Path):
        for program in program_dependencies :
            library_path = program.replace(".","/")
            if program[-1] == '*':
                library_path = library_path[:-1]
                folder_path = project_path /library_path
                new_folder_path = new_project_path / library_path
                if not folder_path.exists() :
                    logger.warning(f"{folder_path.as_posix()} should exists but was not found.")
                    continue
                new_folder_path.parent.mkdir(parents=True, exist_ok=True)

                if new_folder_path.exists():
                    logger.warning(f"folder {new_folder_path.as_posix()} was needed more than once during the process.")
                    shutil.rmtree(new_folder_path)

                self._copy_folder(folder_path, new_folder_path)
                    
            else :
                program_path = project_path / (library_path + JAVA_EXTENSION)
                new_program_path = new_project_path / (library_path + JAVA_EXTENSION)
                if not program_path.exists() :
                    program_folder_path =  project_path / (PROGRAM_PATH + library_path + JAVA_EXTENSION)
                    if not program_folder_path.exists() :
                        logger.warning(f"{program_path.as_posix()} should exists but was not found.")
                        continue
                    program_path = program_folder_path    
                    new_program_path = new_project_path / (PROGRAM_PATH + library_path + JAVA_EXTENSION)
                if new_program_path.exists():   
                    continue
                new_program_path.parent.mkdir(parents=True, exist_ok=True)
                self._copy_file(program_path, new_program_path)

    def _copy_general_java(self, new_project_path : Path, project_path: Path, split : Split, runtime_needs : set):
        for file_path in project_path.iterdir():
            if file_path.is_file:
                new_file_path = new_project_path / file_path.name
                if not new_file_path.exists():
                    if REGISTER_DAO_PATTERN in file_path.name:
                        shutil.copy2(file_path, new_file_path)
                        self._rewrite_register_dao(new_file_path, split)
                    elif file_path.stem in self.general_java_files :
                        if new_file_path.exists():   
                            continue
                        new_file_path.parent.mkdir(parents=True, exist_ok=True)
                        self._copy_file(file_path, new_file_path)
            else :
                logger.error(f"Was not able to copy file : {file_path.as_posix()}")

        for file_path in project_path.parent.iterdir():
            if file_path.is_dir():
                if STARTUP_PATTERN in file_path.name:
                    self._copy_folder(file_path, new_project_path.parent / file_path.name)

        for runtime_include in runtime_needs :
            file_path_end, extention_type, is_file, all_file_in = self.path_parser.parse_legacy(runtime_include)
            if file_path_end is None : 
                continue

            if not all_file_in :
                if not is_file :
                    folder_to_copy = project_path / file_path_end
                    if not folder_to_copy.exists():
                        logger.error(f"While including runtime needs, {folder_to_copy.as_posix()} was not found.")
                        continue
                    new_folder = new_project_path / file_path_end
                    if new_folder.exists():   
                        logger.warning(f"folder {new_folder.as_posix()} was needed more than once during the process.")
                        shutil.rmtree(new_folder)     
                    new_folder.parent.mkdir(parents=True, exist_ok=True)
                    self._copy_folder(folder_to_copy, new_folder)
                else : 
                    if extention_type is None : 
                        folder_to_copy = project_path / file_path_end
                        if not folder_to_copy.exists():
                            logger.error(f"While including runtime needs, {folder_to_copy.as_posix()} was not found.")
                            continue
                        new_folder = new_project_path / file_path_end
                        if new_folder.exists():   
                            continue
                        new_folder.parent.mkdir(parents=True, exist_ok=True)
                        self._copy_file(folder_to_copy, new_folder)
                    elif "*" in extention_type :
                        folder_to_copy = project_path / file_path_end
                        if not folder_to_copy.exists():
                            logger.error(f"While including runtime needs, {folder_to_copy.as_posix()} was not found.")
                            continue
                        for file in folder_to_copy.iterdir():
                            if file.is_file() and file.stem == file_path_end:
                                new_folder = new_project_path / file.name
                                new_folder.parent.mkdir(parents=True, exist_ok=True)
                                if new_folder.exists():   
                                    continue
                                self._copy_file(file, new_folder)
                    else  :
                        folder_to_copy = project_path / (file_path_end + "." + extention_type)
                        if not folder_to_copy.exists():
                            logger.error(f"While including runtime needs, {folder_to_copy.as_posix()} was not found.")
                            continue
                        new_folder = new_project_path / (file_path_end + "." + extention_type)
                        if new_folder.exists():   
                            continue
                        new_folder.parent.mkdir(parents=True, exist_ok=True)
                        self._copy_file(folder_to_copy, new_folder)
            else : 
                folder_to_copy = project_path / file_path_end
                if not folder_to_copy.exists():
                    logger.error(f"While including runtime needs, {folder_to_copy.as_posix()} was not found.")
                    continue

                if not is_file :
                    folder_to_copy = project_path / file_path_end
                    if not folder_to_copy.exists():
                        logger.error(f"While including runtime needs, {folder_to_copy.as_posix()} was not found.")
                        continue
                    new_folder = new_project_path / file_path_end
                    if new_folder.exists():   
                        logger.warning(f"folder {new_folder.as_posix()} was needed more than once during the process.")
                        shutil.rmtree(new_folder)     
                    new_folder.parent.mkdir(parents=True, exist_ok=True)
                    self._copy_folder(folder_to_copy, new_folder)
                else : 
                    if extention_type and "*" in extention_type :
                        for file in folder_to_copy.iterdir():
                            if file.is_file() :
                                new_folder = new_project_path  / file_path_end /  file.name
                                if new_folder.exists():   
                                    continue
                                new_folder.parent.mkdir(parents=True, exist_ok=True)
                                self._copy_file(file, new_folder)
                    else : 
                        for file in folder_to_copy.iterdir():
                            if file.is_file() and file.suffix :
                                new_folder = new_project_path / file_path_end / file.name
                                if new_folder.exists():   
                                    continue
                                new_folder.parent.mkdir(parents=True, exist_ok=True)
                                self._copy_file(file, new_folder)

