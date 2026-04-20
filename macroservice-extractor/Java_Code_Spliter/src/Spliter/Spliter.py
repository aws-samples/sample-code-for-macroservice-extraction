from pathlib import Path
import re

from utils.Enums import ForRegex, SubProjects
from ProgramId import ProgramId
from DependenciesAnalyser import DependenciesAnalyser
from dataClass.Split import Split
from utils.Logger import get_logger
from abc import ABC, abstractmethod

logger = get_logger("Java Code Spliter")

class Spliter(ABC):
    modules : set[str]
    project_name : str
    library_name : str
    project_path : Path
    runtime_included_dict : dict[str,set[str]]
    program_id : ProgramId
    # path for project  set on rename
    map_path : Path
    tsconfig_app_path : Path 
    safe_tsconfig_app_path :Path
    pom_path:Path  
    workspace_path : Path
    dependencies_csv_path : Path
    #TODO to change so it's a setting
    to_split_screen : bool
    daos : set[str]
    groovies_path: Path


    def __init__(self, workspace_path: Path, csv_path: Path, project_name: str, project_path: Path, groovies_path: Path, library_name: str, modules: set[str] = {SubProjects.ENTITIES.value, SubProjects.SERVICE.value}, to_split_screen: bool = False, runtime_included_dict: dict[str,set[str]] = dict(), daos: set[str] = set()):
        super().__init__()   
        self.workspace_path = workspace_path
        self.dependencies_csv_path = csv_path

        self.project_name = project_name
        self.project_path = project_path
        self.library_name = library_name

        self.program_id = ProgramId(workspace_path, self.project_path, self.project_name, self.library_name)

        self.modules = modules
        self.is_limited_screen = False # TODO
        self.to_split_screen = to_split_screen
        self.runtime_included_dict = runtime_included_dict
        self.daos = daos
        self.groovies_path = groovies_path

        if project_name is not None and project_path is not None and library_name  is not None :
            self.update_project_name(project_name, project_path, library_name, groovies_path )
      

    # constants use at multiple time 
    ts_config_name_safe = "tsconfigsafe" 

    @abstractmethod
    def split_all(self, modules: set[str], programs: set[str], skip_dependencies : bool = False  ,  common_programs: set[str] = set()):
        pass

    def update_project_name(self, new_project_name: str, project_path: Path, library_name : str, groovies_path : Path) -> None:
        self.project_name = new_project_name
        self.project_path = project_path
        self.library_name = library_name
        self.groovies_path = groovies_path

        self.map_path : Path = self.project_path / f"{self.project_name}-pom/{self.project_name}-web/angular/src/app/maps" 
        self.tsconfig_app_path : Path = self.project_path / f"{self.project_name}-pom/{self.project_name}-web/angular/src/tsconfig.app.json"
        self.safe_tsconfig_app_path :Path = self.project_path / f"{self.project_name}-pom/{self.project_name}-web/angular/src/{self.ts_config_name_safe}"

    def _load_dependencies(self,  programs: set[str], skip_dependencies : bool = False,  common_programs: set[str] = set()) -> Split:
        """
        Get dependencies with the dependencies Analyser. 
        """

        dependencies_analyser = DependenciesAnalyser(self.project_path ,self.groovies_path, self.library_name, self.project_name, self.workspace_path, self.dependencies_csv_path, self.modules)

        updated_common_list =  self.program_id.update_entries_with_program_ids(common_programs)
        updated_programs = self.program_id.update_entries_with_program_ids(programs)

        dependencies = set(updated_programs)
        dependencies.update(updated_common_list)
        split_dependencies : Split = dependencies_analyser.find_dependencies(dependencies, self.daos, skip_dependencies)

        return split_dependencies
    


    def _rewrite_register_dao(self,file_path : Path, split : Split, daos_done : list[str] = [] ):
        nosplit_register_path : Path = file_path.with_suffix(".nosplit")

        if not nosplit_register_path.exists() :
            file_path.rename(nosplit_register_path)

        with open(nosplit_register_path, 'r') as file:
            lines = file.readlines()

        # Process lines and write back
        with open(file_path, 'w') as file:
            for line in lines:
                is_register_dao_inline = False
                for register_dao in ForRegex.registerDAOList.value:
                    if register_dao in line:
                        is_register_dao_inline = True
                if is_register_dao_inline and not (line.strip()[0] == '*' or line.strip()[:2] in ['//', '/*']) :
                    dao = line.split("FileIds.")[1].split(",")[0].upper()
                    if dao not in split.DAOs :
                        file.write('// ' + line)
                    else : 
                        if dao in daos_done : 
                            logger.warning(f"Dao: {dao} was found more than once in the Register.")
                        daos_done.append(dao)
                        file.write(line)
                else : 
                    file.write(line)

    
    def _remove_web_from_pom(self, new_project_file : Path):

        pom_path = new_project_file / f"{self.project_name}-pom/pom.xml"
        module_to_remove = self.project_name + "-web"
        # Read file
        content = pom_path.read_text()
        
        # Create pattern to match the entire module line
        pattern = rf'\s*<module>{module_to_remove}</module>?'
        
        # Remove the line
        new_content = re.sub(pattern, '', content)
        
        # Write back
        pom_path.write_text(new_content)