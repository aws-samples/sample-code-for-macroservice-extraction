import os
from pathlib import Path
import pickle
import time
from typing import Optional, Tuple

from GrooviesAnalyser import analyze_groovies_folder
from ProgramId import ProgramId
from dataClass.Split import Split
from dataClass.DependenciesAnalysis import DependenciesAnalysis
from utils.Constants import REGISTER_DAO_LOWER
from utils.Enums import ForRegex, SubProjects
from utils.Errors import CantOpenFileException, ModulePathException, FileStateAccessException
from utils.PickleUtil import validate_pickle
from utils.csvUtility import save_dict_in_dict_to_csv, save_dict_to_csv
from utils.FileChangeDetector import is_file_modified
from utils.Logger import get_logger
from utils.timeout import timeout_handler  

logger = get_logger("Java Code Spliter")

class DependenciesAnalyser():
    ignored_cross_dependencies : set[str] = set(["springbootlauncher", "core.helper.BluageUtils", "core.helper.*", "program.utils.SpringbootApplicationBanner", ])
    dependencies_analysis : DependenciesAnalysis
    library_path : str
    library_import : str
    project_path : Path
    pickle_folder : Path
    pickle_path : Path
    project_name : str
    modules : set[str]
    module_service_descriptions : list[str] = ["service","statemachine","screen","report"]
    auto_save = True
    circular_save = False
    cross_dependencies_save = False
    groovies_folder_path : Path
    program_id : ProgramId

    def __init__(self, project_path : Path, groovies_folder_path : Path ,  library_path :str, project_name : str, pickle_folder : Path, dependencies_csv_path:Path, modules : set[str] ):

        self.pickle_folder = pickle_folder 
        self.dependencies_csv_path = dependencies_csv_path
        self.project_path = project_path
        self.library_path = library_path
        # for import, we need "." and we need to remove the first and add it at the end
 
        self.library_import = library_path.replace("/",".")+ "."
        if self.library_import[0] == '.':
            self.library_import = self.library_import[1:]
        self.project_name = project_name
        self.pickle_path : Path = self.pickle_folder / f"{project_name}-dependencies.pkl"
        self.modules = modules 
        self.groovies_folder_path = groovies_folder_path

        self.dependencies_analysis = DependenciesAnalysis()
        self.program_id = ProgramId(pickle_folder,self.project_path, self.project_name, self.library_path)
        self.__load_dependencies()


    def _extend_needed_group(self, needed_group : str, expended_needed_group : set[str], done_group :set[str] = set() ):
        """
        Use the data in the dependencies csv to extend the group of programs needed.
        """
        # needed_group = needed_group.lower()
        expended_needed_group.add(needed_group)
        if needed_group in self.dependencies_analysis.bluage_dependencies_dict and needed_group not in done_group :
            done_group.add(needed_group)
            for group in self.dependencies_analysis.bluage_dependencies_dict[needed_group]:
                if group not in self.dependencies_analysis.group_programs:
                    # l_group = group.lower()
                    l_group = group
                    if l_group in self.dependencies_analysis.bluage_dependencies_dict:
                        self._extend_needed_group(l_group,expended_needed_group, done_group )
                    elif group in self.dependencies_analysis.import_dependencies_dict : 
                        # case when it exists but does not have any dependencies
                        expended_needed_group.add(l_group)
                    else :
                        logger.warning(f"{group} is in the dependency csv but no folder where found with this name. It will be skip.")
                    continue
                
                expended_needed_group.add(group)

    def __update_dao_in_split(self, daos : set[str], split : Split):
        """
        update the Split object with the daos needed from the dao csv.
        """
        for dao in daos :
            if dao not in self.dependencies_analysis.dao_classe:
                logger.warning(f"Dao id {dao} was not found in the FileID.")
                continue
            split.DAOs.add(dao)
            dao_programs = self.dependencies_analysis.dao_classe[dao]
            for dao_program in dao_programs:
                self.__update_dependencies_from_needed_program(dao_program, split)

    def __update_dependencies_from_needed_program (self, program : str, split: Split) :  
        '''
        Update the split info with the web dependencies, the daos uses and all the dependencies need by program
        If the analyze was done correctly, it's not needed to loop inside of each program as their dependencies tree is already in it. 
        '''
        split.program_dependencies[self.dependencies_analysis.program_module_dict[program]].add(program)
        if program in self.dependencies_analysis.screen_dependencies :
            split.web_dependencies.add(self.dependencies_analysis.screen_dependencies[program])

        if program in self.dependencies_analysis.dao_dependencies:
            split.DAOs.update(self.dependencies_analysis.dao_dependencies[program])
    
        for dependency in  self.dependencies_analysis.import_dependencies_dict[program] :
            if dependency in self.dependencies_analysis.screen_dependencies :
                split.web_dependencies.add(self.dependencies_analysis.screen_dependencies[dependency])

            if dependency not in self.dependencies_analysis.program_module_dict and not dependency[-2:] == '.*'  :
                logger.warning(f"{dependency} is probably from a module outside of the dependencies analysis.")
                continue
            elif dependency[-2:] == '.*'  :
                logger.debug(f"{dependency} is an import .*, it will be added into {SubProjects.ENTITIES.value} only.")
                split.program_dependencies[SubProjects.ENTITIES.value].add(dependency)
                continue
            if dependency in self.dependencies_analysis.dao_dependencies:
                split.DAOs.update(self.dependencies_analysis.dao_dependencies[dependency])
            split.program_dependencies[self.dependencies_analysis.program_module_dict[dependency]].add(dependency)      


    def __update_dependencies_from_needed_group(self, expended_needed_group : set[str], split: Split) :    
        
        for needed_group in expended_needed_group :
            split.main_groups.add(needed_group)
            # in case there is a groovy and a folder with the same name we still want to check if there's a program, but we dont want the warning.
            is_groovy = False
            if needed_group in self.dependencies_analysis.groovies_dependencies :
                logger.debug(f"{needed_group} was found in the groovies folder.")
                for program in self.dependencies_analysis.groovies_dependencies[needed_group] : 
                    self.__update_dependencies_from_needed_program(program, split)
                is_groovy = True 
                
            if needed_group.lower() not in self.dependencies_analysis.group_programs :
                if not is_groovy :
                    logger.warning(f"{needed_group} is not a folder in the project. Its dependencies will not be found.")
                continue 

            for program in self.dependencies_analysis.group_programs[needed_group.lower()] : 
                self.__update_dependencies_from_needed_program(program, split)
                    
    def retreive_dependencies(self, needed_groups : set[str], daos : set[str] ) -> Split:
        if len(self.dependencies_analysis.bluage_dependencies_dict) == 0 :
            self.update_full()      

        split : Split = Split()
        split.initiate_modules(self.modules)

        # expend list of group via csv dependecy analysis ( comming from bluage or costumer ) 
        expended_needed_group : set = set()
        for needed_group in needed_groups :  
            self._extend_needed_group(needed_group, expended_needed_group)

        self.__update_dao_in_split(daos, split)
        # Get the dependencies 
        self.__update_dependencies_from_needed_group(expended_needed_group, split)
        return split

    def retreive_dependencies_import_only(self, needed_groups : set[str], daos : set[str] ) -> Split:

        if len(self.dependencies_analysis.import_dependencies_dict) == 0 :
            #get dependencies from import in java 
            self.__extract_and_update_all_import_dependencies()
            if self.auto_save :
                self.__save_dependencies()

        split : Split = Split()
        split.initiate_modules(self.modules)
        
        self.__update_dao_in_split(daos, split)
        self.__update_dependencies_from_needed_group(needed_groups, split)
        return split

    def __load_dependencies(self):
        if self.pickle_path.exists() : 
            with open(self.pickle_path, "rb") as file:
                try :
                    logger.info(f"Loading dependencies Analysis : {self.pickle_path.as_posix()}")
                    dependencies_analysis_extract : DependenciesAnalysis = pickle.load(file)
                    if validate_pickle(dependencies_analysis_extract,DependenciesAnalysis):
                        self.dependencies_analysis = dependencies_analysis_extract
                        return
                    logger.warning(f"{self.pickle_path.as_posix()} is no longer a valid version, it will be ignored.")
                except ModuleNotFoundError :
                    logger.warning(f"{self.pickle_path.as_posix()} was not found, loading last run failed.")

    def __save_dependencies(self):
        if not self.pickle_folder.exists():
            self.pickle_folder.mkdir()
        self.pickle_path.write_bytes(pickle.dumps(self.dependencies_analysis))

    def __extract_and_update_all_import_dependencies(self):
        modified_programs = set()

        # Only clear import dependencies if no existing analysis
        is_new_run = False
        if not self.dependencies_analysis.file_states:
            is_new_run = True
            self.dependencies_analysis.import_dependencies_dict = dict()
            logger.info("First run - processing all files")
        else:
            # Clean up deleted files from existing analysis
            self.__cleanup_deleted_files()
            logger.info("Incremental run - processing only changed files")
            
        # find the register dao and create a matching with the class path : 
        for module in self.modules :
            logger.info(f"Searching for Dao Register in module: {module}.")
            impl_path = self.project_path / f"{self.project_name}-pom/{self.project_name}-{module}/src/main/java/{self.library_path}"
            if not impl_path.exists() :
                logger.error(f"{impl_path.as_posix} does not exists, erreur when trying to analyse {module}")
                raise ModulePathException(module)
            
            self.search_extact_dao_register(impl_path)
            
        #get dependencies from import in java 
        for module in self.modules :
            logger.info(f"Analysing import for module: {module}.")
            impl_path = self.project_path / f"{self.project_name}-pom/{self.project_name}-{module}/src/main/java/{self.library_path}"
            if not impl_path.exists() :
                logger.error(f"{impl_path.as_posix} does not exists, erreur when trying to analyse {module}")
                raise ModulePathException(module)
            
            counters = {"new": 0, "changed": 0, "skipped": 0}
            self.__read_java_folder_to_analyse_import(impl_path, module, self.dependencies_analysis, "", None, counters, modified_programs)
            logger.info(f"Analysis on import for module: {module} is done. New files: {counters['new']}, Changed files: {counters['changed']}, Skipped files: {counters['skipped']}")

        # Use optimized expansion if we have existing analysis
        if not is_new_run and modified_programs:
            logger.info(f"Using optimized expansion for {len(modified_programs)} modified programs")
            self.dependencies_analysis.import_dependencies_dict, self.dependencies_analysis.circular_dependencies_imports_dict = self.__expand_dependencies_dict_optimized(self.dependencies_analysis.import_dependencies_dict, modified_programs)
        elif modified_programs:
            logger.info(f"Using full expansion for {len(modified_programs)} programs")
            self.dependencies_analysis.import_dependencies_dict, self.dependencies_analysis.circular_dependencies_imports_dict = self.__expand_dependencies_dict(self.dependencies_analysis.import_dependencies_dict)
        else:
            logger.info("No modified programs found - skipping dependency expansion")
        
        #extract dao from groovy
        self.dependencies_analysis.groovies_dependencies, self.dependencies_analysis.groovies_names = analyze_groovies_folder(self.groovies_folder_path, self.dependencies_analysis.dao_classe )

        if self.cross_dependencies_save : 
            save_dict_to_csv( self.dependencies_analysis.circular_dependencies_imports_dict, "cross_dependencies_import_result.csv", self.pickle_folder)

    def update_full(self):
        # Check if we have existing analysis to build upon
        if self.dependencies_analysis.file_states:
            logger.info("Found existing analysis, will skip unchanged files during analysis...")
        else:
            logger.info("No existing analysis found, all files will be processed...")
        
        self.__extract_and_update_all_import_dependencies()
       
        #get dependencies from blu Insights
        minimal_dependencies_dict = self.__read_dependecies_csv()

        # create a dict with each program
        self.dependencies_analysis.bluage_dependencies_dict, circular_dependencies_dict = self.__expand_dependencies_dict(minimal_dependencies_dict, self.dependencies_analysis.import_dependencies_dict )
        if self.circular_save :
            save_dict_in_dict_to_csv(circular_dependencies_dict  ,"circular_dependencies_bluage_result.csv" , self.pickle_folder)
        if self.auto_save :
            self.__save_dependencies()

    def __read_java_folder_to_analyse_import(self, 
                                             workdir_path : Path, 
                                             module:str,
                                             dependencies_analysis : DependenciesAnalysis  = DependenciesAnalysis(), 
                                             program_library :str = "" , 
                                             program_group : Optional[str] = None,
                                             counters: Optional[dict] = None,
                                             modified_programs: Optional[set] = None ) ->  DependenciesAnalysis :
        """
        Read all folder from the workdir path to find java and analyse their import.
        Will update the dependenciesAnalysis if given, else will create a new one
        """
        if counters is None:
            counters = {"new": 0, "changed": 0, "skipped": 0}
            
        for file_path in workdir_path.iterdir():
            if file_path.is_dir():
                
                # first folder give us the name of the program for the next folder and files.
                new_program_group = program_group
                if program_group is None and file_path.name.lower() != "program"  :
                    new_program_group = file_path.name.lower()   

                if file_path.name.lower() == "program"  :
                    self.__read_java_folder_to_analyse_import(file_path, module, dependencies_analysis, "", None, counters, modified_programs)
                else :
                    if program_library == "":
                        new_program_library = file_path.name
                    else : 
                        new_program_library = program_library + "." + file_path.name
                    self.__read_java_folder_to_analyse_import(file_path, module, dependencies_analysis, new_program_library, new_program_group, counters, modified_programs)

            elif ".java" in file_path.name  :
                # Check if file was modified and skip if not
                relative_path = file_path.relative_to(self.project_path).as_posix()
                last_state = dependencies_analysis.file_states.get(relative_path)
                is_modified, current_state = is_file_modified(file_path, last_state)
                
                if current_state is None:
                    raise FileStateAccessException(file_path.as_posix())
                
                if not is_modified:
                    counters["skipped"] += 1
                    # even for debug this add to many logs, only add it if there's an issue.
                    # logger.debug(f"Skipping {file_path.name} - not modified")
                    continue
                
                # Track if file is new or changed
                if last_state is None:
                    counters["new"] += 1
                else:
                    counters["changed"] += 1
                                
                new_program_group = program_group
                if new_program_group is None :
                    new_program_group = file_path.stem.lower()   

                if program_library == "":
                    new_program_library = file_path.stem
                else : 
                    new_program_library = program_library + "." + file_path.stem

                if modified_programs is not None:
                    modified_programs.add(new_program_library)

                dependencies_analysis.program_module_dict[new_program_library] = module
                if new_program_group not in dependencies_analysis.group_programs:
                    dependencies_analysis.group_programs[new_program_group] = set()
                dependencies_analysis.group_programs[new_program_group].add(new_program_library)
                

                # we have an issue were eclipse sometime lock for ever files.
                # Python does nothing and juste wait, so we add a time out after a 30 seconds.
                no_error = False 
                number_of_error = 0 
                cross_dependencies_found : set[str] = set()
                while not no_error :
                    try:
                        temp_cross_dependencies_found = timeout_handler(self.__read_java_import_to_update_dependecies, (file_path, dependencies_analysis, new_program_group, new_program_library) ,30)
                        if temp_cross_dependencies_found: 
                            cross_dependencies_found = temp_cross_dependencies_found
                        no_error = True
                    except TimeoutError:
                        number_of_error += 1 
                        if number_of_error > 2 :
                            logger.error(f"Impossible to analyse {file_path}. Process has stop, please check that your file is not locked by another process.")
                            raise  CantOpenFileException(file_path.as_posix())

                        logger.error(f"Impossible to open {file_path}, retry it in 5 seconds")
                        time.sleep(5)


                if '.screen' in new_program_library :
                    screen_name, screen_dependency = self.extract_screen_name(file_path)
                    if screen_name is not None and screen_name != "" :
                        dependencies_analysis.screen_dependencies[new_program_library] = screen_name
                    if screen_dependency is not None and screen_name != "" :
                        screen_dependency_full = new_program_library.split(".")[:-1]
                        screen_dependency_full.append(screen_dependency)
                        screen_dependency_full = ".".join(screen_dependency_full)
                        dependencies_analysis.import_dependencies_dict[new_program_library].add(screen_dependency_full)
                        


                if cross_dependencies_found is not None and len(cross_dependencies_found) > 0:
                    dependencies_analysis.cross_dependencies_imports_dict[new_program_library] = cross_dependencies_found
                
                # Update file state after processing
                relative_path = file_path.relative_to(self.project_path).as_posix()
                dependencies_analysis.file_states[relative_path] = current_state  

        return dependencies_analysis 

    def __cleanup_deleted_files(self):
        """Remove deleted files from file states and import dependencies"""
        deleted_files = []
        groovy_count = 0
        dao_count = 0
        program_count = 0
        
        for relative_path in list(self.dependencies_analysis.file_states.keys()):
            file_path = self.project_path / relative_path
            if not file_path.exists():
                deleted_files.append(relative_path)
        
        for relative_path in deleted_files:
            # Remove from file states
            del self.dependencies_analysis.file_states[relative_path]
            
            # Find and remove from import_dependencies_dict
            # Convert file path to program name to match import_dependencies_dict keys
            if relative_path.endswith('.java'):
                # Convert path like "project-pom/project-service/src/main/java/com/example/Program.java" 
                # to program name like "Program" or "package.Program"
                java_path = relative_path.replace('.java', '')
                if '/src/main/java/' in java_path:
                    program_path = java_path.split('/src/main/java/')[1]
                    program_name = program_path.replace('/', '.')
                    if program_name in self.dependencies_analysis.import_dependencies_dict:
                        del self.dependencies_analysis.import_dependencies_dict[program_name]
                    
                    # Remove from program_module_dict
                    if program_name in self.dependencies_analysis.program_module_dict:
                        del self.dependencies_analysis.program_module_dict[program_name]
                    
                    # Remove from screen_dependencies
                    if program_name in self.dependencies_analysis.screen_dependencies:
                        del self.dependencies_analysis.screen_dependencies[program_name]
                    
                    # Remove from group_programs
                    for group_name in list(self.dependencies_analysis.group_programs.keys()):
                        if program_name in self.dependencies_analysis.group_programs[group_name]:
                            self.dependencies_analysis.group_programs[group_name].discard(program_name)
                            # Remove empty groups
                            if not self.dependencies_analysis.group_programs[group_name]:
                                del self.dependencies_analysis.group_programs[group_name]
                    
                    # Remove from dao_dependencies and clean dao_classe
                    if program_name in self.dependencies_analysis.dao_dependencies:
                        dao_count += 1
                        # Get DAO IDs before removing
                        dao_ids = self.dependencies_analysis.dao_dependencies[program_name].copy()
                        del self.dependencies_analysis.dao_dependencies[program_name]
                        
                        # Clean dao_classe - remove this program from DAO class sets
                        for dao_id in dao_ids:
                            if dao_id in self.dependencies_analysis.dao_classe:
                                self.dependencies_analysis.dao_classe[dao_id].discard(program_name)
                                # Remove empty DAO entries
                                if not self.dependencies_analysis.dao_classe[dao_id]:
                                    del self.dependencies_analysis.dao_classe[dao_id]
                    else:
                        program_count += 1
            
            # Remove from groovies if it's a groovy file
            if relative_path.endswith('.groovy'):
                groovy_count += 1
                # Find groovy ID by checking groovies_names
                groovy_id_to_remove = None
                for groovy_id, groovy_name in self.dependencies_analysis.groovies_names.items():
                    if relative_path in groovy_name or file_path.name in groovy_name:
                        groovy_id_to_remove = groovy_id
                        break
                
                if groovy_id_to_remove:
                    if groovy_id_to_remove in self.dependencies_analysis.groovies_names:
                        del self.dependencies_analysis.groovies_names[groovy_id_to_remove]
                    if groovy_id_to_remove in self.dependencies_analysis.groovies_dependencies:
                        del self.dependencies_analysis.groovies_dependencies[groovy_id_to_remove]
            
            logger.debug(f"Removed deleted file from analysis: {relative_path}")
        
        # Log cleanup statistics
        if deleted_files:
            logger.info(f"Removed {len(deleted_files)} files from analysis that were deleted from codebase since last run - Programs: {program_count}, DAOs: {dao_count}, Groovies: {groovy_count}")

    def __read_java_import_to_update_dependecies(self, file_path : Path, dependencies_analysis : DependenciesAnalysis, group : str, program_name :str ) -> set[str]:
        """
        Read a file to analyse its import.
        Will update the dependenciesAnalysis if given with the dependencies
        """
        cross_dependencies : set[str] = set()
        dependencies_analysis.import_dependencies_dict[program_name] = set()

        is_in_spring = False

        with file_path.open(mode='r', errors="ignore") as open_file:
            for line in open_file:
                if len(line.strip()) < 5 or line.strip()[0] == '*' or line.strip()[:2] in ['//', '/*']:
                    # skip commented  lines
                    continue 
                                
                if "@Import({" in line :
                    is_in_spring = True
                if "})" in line :
                    is_in_spring = False

                if "withParam(" in line : 
                    line_parts = line.split('"')
                    number_of_param = ( len(line_parts) - 1 ) // 2 # logic is there always something at the left of a pair of " [--> /2] and something a the beggining [--> -1]
                    for param in range(0, number_of_param ):
                        dependencie = line_parts[1 + param *2]
                        if dependencie not in  dependencies_analysis.dao_classe : 
                            # in case we need the id to be uppercase 
                            dependencie = dependencie.upper()
                        
                        if dependencie in  dependencies_analysis.dao_classe : 
                            dao_programs = dependencies_analysis.dao_classe[dependencie]
                            dependencies_analysis.import_dependencies_dict[program_name].update(dao_programs)
                            
                if " class " in line or " interface " in line:
                    extend_unsplit = None
                    implements_unsplit = None
                    if "extends" in line and "implements" in line :
                        line_parts = line.split("extends ")
                        line_parts = line_parts[1].split(" implements ")
                        extend_unsplit = line_parts[0].strip()
                        implements_unsplit = line_parts[1].replace("{","").strip()

                    elif "extends" in line :
                        line_parts = line.split("extends ")
                        extend_unsplit = line_parts[1].replace("{","").strip()

                    elif "implements" in line :
                        line_parts = line.split(" implements ")
                        implements_unsplit = line_parts[1].replace("{","").strip()
                      

                    if extend_unsplit is not None:
                        # in case of a interface, java can have multiple extended 
                        extends  = extend_unsplit.split(",")
                        for extend in extends : 
                            program_extend = self.__check_dependency_in_folder(file_path, program_name, extend.strip())
                            if program_extend is not None : 
                                dependencies_analysis.import_dependencies_dict[program_name].add(program_extend) 

                    if implements_unsplit is not None:
                        implements  = implements_unsplit.split(",")
                        for implement in implements :
                            program_implement = self.__check_dependency_in_folder(file_path, program_name, implement.strip())
                            if program_implement is not None : 
                                dependencies_analysis.import_dependencies_dict[program_name].add(program_implement)
                    continue
                
                # if line is an import and has the local library name in it, split to find the program name
                # if all principle are respected, name should be right after library_path
                if ("import" in line or (is_in_spring and ".class" in line)  ) and self.library_import in line.lower() :
                    dependencie = None
                    if is_in_spring :
                        # spring boot import are a bit different than the normal imports
                        line_clean = line.replace(";","").replace("\r","").replace("\n","")

                        dependencie_lines = line_clean.split(",")
                        # case where we have  multiple dependencies on the same line 
                        for dependencie_line in dependencie_lines:
                            if ".class" in dependencie_line and self.library_import in dependencie_line.lower()  :
                                dependencie_parts = dependencie_line.split(self.library_import)
                                dependencie = dependencie_parts[1].replace(".class","")
                                dependencie = dependencie.strip()
                                dependencies_analysis.import_dependencies_dict[program_name].add(dependencie) 
                    else :
                        line_parts = line.split(self.library_import)
                        dependencie = line_parts[1].replace(";","").replace("\r","").replace("\n","")
                        dependencie = dependencie.strip()
                        dependencies_analysis.import_dependencies_dict[program_name].add(dependencie) 
                    if dependencie is not None and "common" not in dependencie and dependencie not in self.ignored_cross_dependencies and group not in dependencie:
                    # common and self module are not cross dependencies 
                        cross_dependencies.add(dependencie)

                # Find DAOs dependencies via the FilesIds
                # we need to skip the Dao itself, because of the duplication, it caused issue with the fileId
                if "FileIds." in line and REGISTER_DAO_LOWER not in file_path.name.lower() and 'dao.' not in program_name :
                    line_parts = line.split("FileIds.")
                    if len(line_parts) > 2 :
                        logger.warning(f"More than one File ids on the same line for program {file_path.as_posix()}")
                        continue
                    dao_dependencie = line_parts[1]
                    if ")" in dao_dependencie:
                        # from dao uses
                        dao_dependencie = dao_dependencie.split(")")[0]
                    if ";" in dao_dependencie: 
                        # from  return statement 
                        dao_dependencie = dao_dependencie.split(";")[0]
                    if program_name not in dependencies_analysis.dao_dependencies:
                        dependencies_analysis.dao_dependencies[program_name] = set()

                    dao_dependencie = dao_dependencie.split(",")[0]
                    dependencies_analysis.dao_dependencies[program_name].add(dao_dependencie)
                    
                    if dao_dependencie not in  dependencies_analysis.dao_classe :
                        logger.warning(f"Dao {dao_dependencie} was not found in the FileIds definition.{os.linesep} This Dao was call inside of {program_name}")
                        continue
                    dependencies_analysis.import_dependencies_dict[program_name].update(dependencies_analysis.dao_classe[dao_dependencie])

                    
        return cross_dependencies
                    

    def __read_dependecies_csv(self) -> dict[str, set[str]] :
        logger.info(f"Starting reading dependencies in {self.dependencies_csv_path}")
        file_dependencies_dict :dict[str, set[str]] = dict()
        with open(self.dependencies_csv_path, "r") as open_file:
            dependencies_set :set[str] = set()
            main_program : str  = ""
            for line in open_file : 
                line = line.lower()
                split_line = line.split(";")
                if len(split_line) == 1 :
                    # skip if line is empty 
                    continue

                if not split_line[0] == "":
                    if len(dependencies_set):
                        file_dependencies_dict[main_program] = dependencies_set

                    main_program = split_line[0].split(".")[0].replace("\r\n","").replace("\n","")
                    dependencies_set = set()

                else :
                    re_split_line = split_line[1].split(".")
                    # TODO make this a setting
                    if "." not in split_line[1] or "cl" in re_split_line[1] or "sql" in re_split_line[1] or "rpg" in re_split_line[1] or "cbl" in re_split_line[1]:
                        new_dependencies = split_line[1].split(".")[0].replace("\r\n","").replace("\n","")
                        dependencies_set.add(self.program_id.update_entrie_with_program_id(new_dependencies))

            file_dependencies_dict[main_program] = dependencies_set      

        logger.info(f"Extracting dependency from {self.dependencies_csv_path} is done.")
        return file_dependencies_dict       

    def __expand_dependencies_dict(
            self,
            minimal_dependencies_dict: dict[str, set[str]], 
            to_merge_dependencies_dict :  Optional[dict[str, set[str]]] = None ) -> Tuple[dict[str, set[str]], dict[str, dict[str, set[str]]]]: 
        
        full_dependencies_dict :dict[str, set[str]] = dict()
        circular_dependencies_dict : dict[str, dict[str, set[str]]] =  dict() 
        for program in minimal_dependencies_dict :
            if program in full_dependencies_dict:
                continue
            done_dependencies : list[str] = []
            steps : list[str] = [] 
            self.__update_dependencies_program(program, minimal_dependencies_dict, full_dependencies_dict, to_merge_dependencies_dict, circular_dependencies_dict, done_dependencies, steps)

        return full_dependencies_dict , circular_dependencies_dict
    
    def __expand_dependencies_dict_optimized(
            self,
            minimal_dependencies_dict: dict[str, set[str]], 
            modified_programs: set[str],
            to_merge_dependencies_dict :  Optional[dict[str, set[str]]] = None ) -> Tuple[dict[str, set[str]], dict[str, dict[str, set[str]]]]:
        
        # Start with existing expanded dependencies
        full_dependencies_dict = self.dependencies_analysis.import_dependencies_dict.copy()
        circular_dependencies_dict = self.dependencies_analysis.circular_dependencies_imports_dict.copy()
        
        # Find all programs that depend on modified programs (need re-expansion)
        programs_to_reexpand = set(modified_programs)
        
        # Add programs that depend on modified programs
        for program, deps in full_dependencies_dict.items():
            if deps.intersection(modified_programs):
                programs_to_reexpand.add(program)
        
        # Re-expand only affected programs
        for program in programs_to_reexpand:
            if program in minimal_dependencies_dict:
                done_dependencies = []
                steps = []
                self.__update_dependencies_program(program, minimal_dependencies_dict, full_dependencies_dict, to_merge_dependencies_dict, circular_dependencies_dict, done_dependencies, steps)
        
        logger.info(f"Optimized expansion: re-expanded {len(programs_to_reexpand)} programs instead of {len(minimal_dependencies_dict)}")
        return full_dependencies_dict, circular_dependencies_dict
                

    def __update_dependencies_program(
            self, 
            program :str ,  
            minimal_dependencies_dict: dict[str, set[str]], 
            full_dependencies_dict :dict[str, set[str]],
            to_merge_dependencies_dict : Optional[dict[str, set[str]]] , 
            circular_dependencies_dict : dict[str, dict[str, set[str]]] ,
            done_dependencies : list[str],
            last_steps : list[str] ) : 

        present_steps = last_steps.copy()
        present_steps.append(program)
        new_set = set() 
        done_dependencies.append(program)
        for dependencie in minimal_dependencies_dict[program] : 
            if program == dependencie :
                continue

            new_set.add(dependencie)

            # circular dependencies most be look for, else we have an infinit loop
            if dependencie in present_steps:
                dependencies_list:str = f"({'->'.join(present_steps[present_steps.index(program):])})"
                if dependencie in circular_dependencies_dict :
                    if program in circular_dependencies_dict[dependencie]:
                        circular_dependencies_dict[dependencie][program].add(dependencies_list)
                    else : 
                        circular_dependencies_dict[dependencie][program] = {dependencies_list}
                else :
                    circular_dependencies_dict[dependencie] = {program : {dependencies_list}}
                
                dependencies_list:str = f"({'->'.join(present_steps[present_steps.index(dependencie):present_steps.index(program)])})"
                if program in circular_dependencies_dict :
                    if dependencie in circular_dependencies_dict[program]:
                        circular_dependencies_dict[program][dependencie].add(dependencies_list)  
                    else :
                        circular_dependencies_dict[program][dependencie] = {dependencies_list}
                else :
                    circular_dependencies_dict[program] = {dependencie : {dependencies_list}}
                continue

            # if we have the full dependencie, we dont need to retrace,
            # else we retrace the full dependencies tree 
            if dependencie in full_dependencies_dict :
                new_set.update(full_dependencies_dict[dependencie])
            elif dependencie in minimal_dependencies_dict :
                self.__update_dependencies_program(dependencie, minimal_dependencies_dict, full_dependencies_dict, to_merge_dependencies_dict, circular_dependencies_dict, done_dependencies, present_steps)
                new_set.update(full_dependencies_dict[dependencie])
            
            
        
        # add dependencies only for the import to work
        # often needed when we have import module
        if to_merge_dependencies_dict is not None and  program in to_merge_dependencies_dict :
            new_set.update(to_merge_dependencies_dict[program])

        if program in circular_dependencies_dict :
            for circular_program in circular_dependencies_dict[program].keys():
                if circular_program in full_dependencies_dict :
                    new_set.add(circular_program)
                    full_dependencies_dict[circular_program].add(program)

                    new_set.update(full_dependencies_dict[circular_program])
                    full_dependencies_dict[circular_program].update(new_set)

                    
        full_dependencies_dict[program] = new_set

    def extract_screen_name(self,file_path:Path):
        """
        Very sensible extraction of the name of screen use in our split.
        Possisble issue with order project
        """
        found_id = False
        found_super = False
        
        super_class = None
        screen_name = None

        with file_path.open(mode='r') as open_file:
            lines = open_file.readlines()

        for position_line in range(0,len(lines)):
            line : str = lines[position_line]
            if "public String getComponentId() {" in line:
                line = lines[position_line + 1]
                line_split = line.split('"')
                line_split = line_split[1].split("-")
                found_id = True
                screen_name = line_split[0]
            

            if 'super(new' in line :
                line_split = line.split("new ")
                found_super = True
                if len(line_split) > 1 :
                    line_split = line_split[1].split("()")
                    super_class = line_split[0]

            if found_id and found_super :
                return screen_name, super_class
                
        return screen_name, super_class
    
    def search_extact_dao_register(self, module_path : Path, daos_found : list[str] = [] ):
        for file_path in module_path.iterdir():
            if file_path.is_file() : 
                if REGISTER_DAO_LOWER in file_path.name.lower():
                    self.__extract_dao_from_register(file_path, daos_found)

    def __extract_dao_from_register(self, file_path : Path, daos_found : list[str]) :
        logger.info(f"Extracting Dao from {file_path.as_posix()}.")
        
        with open(file_path, "r") as open_file:
            for line in open_file:
                # check if at least one  of the register possible name is in the line.
                # can have multiple with gapwalk changing version
                is_register_dao_inline = False
                for register_dao in ForRegex.registerDAOList.value:
                    if register_dao in line:
                        is_register_dao_inline = True

                if is_register_dao_inline and not (len(line.strip()) < 5 or line.strip()[0] == '*' or line.strip()[:2] in ['//', '/*']):
                    try :
                        line_parts = line.split("FileIds.")[1].split(",")
                        dao_name = line_parts[0].upper()
                        dao_class = line_parts[1].split(self.library_import)[1].split(".class")[0]
                        if dao_name in daos_found :
                            logger.warning(f"Duplicate File Ids found in Dao registers, please look for {dao_name}. It's recommanded to not use the same more than once.")
                            # We can no longuer skip the duplication as we can now have more than one register map. 
                            # continue
                        daos_found.append(dao_name)
                        if dao_name not in self.dependencies_analysis.dao_classe:
                            self.dependencies_analysis.dao_classe[dao_name] = set()
                        self.dependencies_analysis.dao_classe[dao_name].add(dao_class)

                        if dao_class not in self.dependencies_analysis.dao_dependencies :
                            self.dependencies_analysis.dao_dependencies[dao_class]= set()
                        self.dependencies_analysis.dao_dependencies[dao_class].add(dao_name)

                    except Exception as exception : 
                        logger.error(f"An error occured during the extraction of {file_path.name}. The file is no longer in the right format." )


    def __check_dependency_in_folder(self, folder_path: Path, present_class : str  , unsured_class_name : str) -> Optional[str]:
        """
        When we are not sure if we need to add a dependency. When files are in the same folder, they do not need import.
        To do a quick check, we simply check the file in the 
        """
        file_path = folder_path.parent / f"{unsured_class_name}.java"
        if not file_path.exists():
            return None
        new_class_name = present_class.split(".")[:-1]
        new_class_name.append(unsured_class_name)
        return ".".join(new_class_name)
        

    def find_dependencies(self,  programs: set[str], daos : set[str], skip_dependencies : bool = False) -> Split:
        """
        Create and return the split file with all the  dependencies depending on the extraction type.  
        """

        logger.info("Generating dependencies using DependenciesAnalyser.py ...")
        if skip_dependencies :
            split_dependencies = self.retreive_dependencies_import_only(programs, daos)
        else :
            split_dependencies = self.retreive_dependencies(programs, daos)

        return split_dependencies