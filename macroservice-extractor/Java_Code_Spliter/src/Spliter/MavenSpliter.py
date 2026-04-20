import json
from pathlib import Path
import xml.etree.ElementTree as ET

from Spliter.Spliter import Spliter
from utils.Enums import SubProjects
from dataClass.Split import Split
from utils.XmlUtility import get_or_create
from utils.Errors import ImpossibleToChangeFilneNameException, InvalidXmlFileException
from utils.Logger import get_logger
from utils.Constants import POM_SUFFIX, WEB_SUFFIX, MODULE_SEPARATOR, JAVA_SOURCE_PATH, JAVA_EXTENSION, NOSPLIT_EXTENSION, REGISTER_DAO_LOWER

logger = get_logger("Java Code Spliter")

class MavenSpliter(Spliter):

    def __init__(self, workspace_path: Path, csv_path: Path, project_name: str, project_path: Path, groovies_path: Path, library_name: str, modules: set[str] = {SubProjects.ENTITIES.value, SubProjects.SERVICE.value}, to_split_screen: bool = False, runtime_included_dict: dict[str,set[str]] = dict(), daos: set[str] = set()):
        super().__init__(workspace_path, csv_path, project_name, project_path, groovies_path, library_name, modules, to_split_screen, runtime_included_dict, daos)     
      

    # constants use at multiple time 
    ts_config_name_safe = "tsconfigsafe" 

    def check_split(self, subs_project: set[str]):
        """
        Look if the project is ready to get split.
        Will always look for the web,

            Parameters:
                    project_path (Path):  path where the project's pom is.
                    subs_project (list[str]) : list of sub project to split ( normaly is services and entities )

            return True if there's still file for a split. 

        """
        files_exists = False
        self.safe_tsconfig_app_path :Path = self.project_path / f"{self.project_name}{POM_SUFFIX}/{self.project_name}{WEB_SUFFIX}/angular/src/{self.ts_config_name_safe}"
        files_exists =  files_exists or self.safe_tsconfig_app_path.exists()
        for sub_project in subs_project :
            pom_path :Path = self.project_path / f"{self.project_name}{POM_SUFFIX}" / f"{self.project_name}{MODULE_SEPARATOR}{sub_project}" / f"pom.xml{NOSPLIT_EXTENSION}"
            files_exists =  files_exists or pom_path.exists()

        return files_exists 
    
    def split_all(self, modules: set[str], programs: set[str], skip_dependencies : bool = False  ,  common_programs: set[str] = set()):

        split : Split = self._load_dependencies( programs, skip_dependencies, common_programs )

        for module in modules :
            logger.info(f"Starting split on {self.project_name}{MODULE_SEPARATOR}{module}...")
            logger.info(f"Splitting {self.project_name}{MODULE_SEPARATOR}{module} Pom.")
            self.__split_pom( module, split)
            # Register Dao can change name from project to project, some have multiple 
            module_path: Path = self.project_path / f"{self.project_name}{POM_SUFFIX}/{self.project_name}{MODULE_SEPARATOR}{module}/{JAVA_SOURCE_PATH}/{self.library_name}"
            for file_path in module_path.iterdir():
                if file_path.is_file() : 
                    if REGISTER_DAO_LOWER in file_path.name.lower():
                        self.__split_dao(file_path, split)
        
            logger.info(f"Split on {self.project_name}{MODULE_SEPARATOR}{module} is done.")

        if not self.to_split_screen :
            logger.info(f"{self.project_name}{WEB_SUFFIX} was skip.")
        else :
            logger.info(f"Splitting {self.project_name}{WEB_SUFFIX}...")
            self.__split_ts_config(split)
            logger.info(f"Split on {self.project_name}{WEB_SUFFIX} is done.")

        return True


    def unsplit_all(self, modules: set[str]):
        total_success = True
        for module in modules :
            logger.info(f"Un-splitting {self.project_name}-{module}...")
            success = self.__unsplit_pom( module)
            total_success = total_success and success
            if not success:
                logger.error(f"{self.project_name}-{module} did not unsplit correctly !")
            else:
                logger.info(f"{self.project_name}-{module} unsplit is done.")
            # Register Dao can change name from project to project, some have multiple 
            module_path: Path = self.project_path / f"{self.project_name}-pom/{self.project_name}-{module}/src/main/java/{self.library_name}"
            for file_path in module_path.iterdir():
                if file_path.is_file() : 
                    if REGISTER_DAO_LOWER in file_path.name.lower():
                        success = self.__unsplit_dao(file_path)
                        total_success = total_success and success
                        if not success:
                            logger.error(f"{file_path.as_posix()} did not unsplit correctly !")
                        else:
                            logger.info(f"{file_path.as_posix()} unsplit is done.")

        logger.info(f"Un-splitting {self.project_name}-web...")
        total_success =  total_success and self.__unsplit_ts_config()
        if not success :
            logger.error(f"{self.project_name}-web did not unsplit correctly!")
        else:
            logger.info(f"{self.project_name}-web unsplit is done.")   

        return total_success and success
 
    def update_split(self, modules: set[str], programs: set[str], skip_dependencies : bool = False  ,  common_programs: set[str] = set()):

        split : Split = self._load_dependencies(programs, skip_dependencies, common_programs ) 
        success = True
        for module in modules :
            logger.info(f"Updating {self.project_name}-{module} Split...")
            success = self.__update_split_pom(module, split)
            if  not success: 
                break
            logger.info(f"Update {self.project_name}-{module} is done.")
            # Register Dao can change name from project to project, some have multiple 
            module_path: Path = self.project_path / f"{self.project_name}-pom/{self.project_name}-{module}/src/main/java/{self.library_name}"
            for file_path in module_path.iterdir():
                if file_path.is_file() : 
                    if REGISTER_DAO_LOWER in file_path.name.lower():
                        self.__update_split_dao(file_path, split)
                        if not success: 
                            break
            if  not success: 
                break

        if success:
            if not self.to_split_screen :
                logger.info(f"{self.project_name}-web was skip.")
            else :
                logger.info(f"Updating {self.project_name}-web split...")
                success = self.__update_ts_config( split)
                logger.info(f"Update on {self.project_name}-web is done.")

        if not success :
            logger.error(f"Please un-split and redo the split to reset your working space.")
        return True
    
    def __split_pom(self, sub_project: str, split: Split):
        """
        Adds split configuration to the pom.xml of the specified project.
        """

        pom_path = self.project_path / f"{self.project_name}-pom/{self.project_name}-{sub_project}/pom.xml"
        pom_xml = ET.parse(pom_path)

        self.__update_xml_pom(pom_xml, sub_project, split ) # type: ignore
        # backup the original pom
        nosplit_pom_path : Path = pom_path.with_suffix(".nosplit")
        if not nosplit_pom_path.exists() :
            pom_path.rename(nosplit_pom_path)

        # save new pom
        ET.indent(pom_xml, "\t")
        pom_xml.write(pom_path, xml_declaration=True, encoding="UTF-8")

    def __unsplit_pom(self, sub_project: str):
        """
        Removes split configuration from the pom.xml of the specified project.
        """
        pom_path :Path = self.project_path / f"{self.project_name}-pom/{self.project_name}-{sub_project}/pom.xml"
        nosplit_pom_path : Path = self.project_path / f"{self.project_name}-pom/{self.project_name}-{sub_project}/pom.nosplit"
        if not pom_path.exists() and not nosplit_pom_path.exists():
            logger.error(f"Can't find neither {pom_path} nor {nosplit_pom_path}")
            return False
        if not pom_path.exists() :
            logger.error(f"Can't find  {pom_path}.")
            return False
        if not nosplit_pom_path.exists() :
            logger.error(f"Can't find  {nosplit_pom_path}.")
            return False
        pom_path.unlink()
        try : 
            nosplit_pom_path.replace(pom_path)
        except Exception as exception: 
            raise ImpossibleToChangeFilneNameException(exception)
        
        return True

 
    def __update_split_pom(self, sub_project: str, split: Split) -> bool:
        
        pom_path = self.project_path / f"{self.project_name}-pom/{self.project_name}-{sub_project}/pom.xml"
        nosplit_pom_path : Path = pom_path.with_suffix(".nosplit")
        if not nosplit_pom_path.exists() :
            logger.error(f"The file : {nosplit_pom_path.as_posix()} is missing and the update cannot continue.")
            return False
        pom_xml = ET.parse(pom_path)
        
        self.__update_xml_pom(pom_xml, sub_project, split ) # type: ignore

        # save new pom
        ET.indent(pom_xml, "\t")
        pom_xml.write(pom_path, xml_declaration=True, encoding="UTF-8")

        return True

    def __split_ts_config(self, split: Split ) :

        if self.is_limited_screen : 
            config_data = self.__create_config_for_ts_file(self.tsconfig_app_path, list(split.basic_program))
        else : 
            config_data = self.__create_config_for_ts_file(self.tsconfig_app_path, list(split.web_dependencies))

        self.tsconfig_app_path.rename(self.safe_tsconfig_app_path)
        with open(self.tsconfig_app_path, 'w') as new_config_file:
            json.dump(config_data, new_config_file)


    def __unsplit_ts_config(self) -> bool:
        warnings : list [str] = [] 

        for folder in self.map_path.iterdir():
            if folder.is_dir():
                for file in folder.iterdir():
                    if "notmodule" in file.name :
                        try:
                            new_name = file.name.replace("notmodule","module")
                            file.rename(file.with_name(new_name))
                        except:
                            warnings.append(f"{file.name} could not be rename to .module. It was remove.")
                            file.unlink()           

        try : 
            if not self.safe_tsconfig_app_path.exists():
                logger.error(f"Can't find {self.safe_tsconfig_app_path.as_posix()}.")
                return False

            self.tsconfig_app_path.unlink()  
            self.safe_tsconfig_app_path.rename(self.tsconfig_app_path)
        except Exception as exception: 
            raise ImpossibleToChangeFilneNameException(exception)
        
        return True
            

    def __update_ts_config(self, split: Split):
        
        if self.is_limited_screen : 
            config_data = self.__create_config_for_ts_file(self.tsconfig_app_path, list(split.basic_program))
        else : 
            config_data = self.__create_config_for_ts_file(self.tsconfig_app_path, list(split.web_dependencies))

        with open(self.tsconfig_app_path, 'w') as new_config_file:
            json.dump(config_data, new_config_file)

    def __create_config_for_ts_file(self, ts_file :Path, full_dependencies : list[str]):
        
        with open( ts_file ) as config_file : 
            config_data = json.load(config_file)

        #get old important dependencies
        new_include = []
        for included_path in config_data["include"]:
            if "app/maps" not in included_path:
                new_include.append(included_path)


        # add common dependency to web
        full_dependencies.extend(["common","utility"])
        for folder in self.map_path.iterdir():
            if folder.is_dir() :
                is_not_needed = True
                for dependency in full_dependencies :
                # matching with the folder to be sure to add only the things and with the right name 
                    if dependency.lower() in folder.name.lower():
                        new_include.append("app/maps/" + folder.name + "/index.ts")
                        is_not_needed = False
                        break

                for file in folder.iterdir():
                    if "module" in file.name :
                        if is_not_needed and "notmodule" not in file.name :
                            new_name = file.name.replace("module","notmodule")
                            file.rename(file.with_name(new_name))
                        elif not is_not_needed and "notmodule" in file.name :
                            new_name = file.name.replace("notmodule","module")
                            file.rename(file.with_name(new_name))                 

        config_data["include"] = new_include
        return config_data

    def __update_xml_pom(self, pom_xml: ET.ElementTree,  sub_project: str, split: Split):
        name_space = {"m": "http://maven.apache.org/POM/4.0.0"}
        ET.register_namespace("", name_space["m"])

        if pom_xml is None or pom_xml.getroot() is None:
            raise InvalidXmlFileException("pom.xml")
        
        config = pom_xml.getroot().find(".//m:artifactId[.='maven-compiler-plugin']/../m:configuration", name_space) # type: ignore

        if config is None:
            raise ValueError("Maven compiler plugin configuration not found")

        # set debug true
        get_or_create(config, "debug", name_space).text = "true"

        # set debuglevel
        get_or_create(config, "debuglevel", name_space).text = "source,lines,vars"

        # prepare includes
        # start with all the common folder 
        include_list : list[str] = list([f"{self.library_name}/*{JAVA_EXTENSION}"] )
        include_list += [f"{self.library_name}/{to_include}" for to_include in self.runtime_included_dict[sub_project]]

        if sub_project ==  SubProjects.SERVICE.value:
            for group in split.main_groups: 
                dep_cap = group.capitalize()

                # program/ folder
                include_list += [f"{self.library_name}/program/{dep_cap}{JAVA_EXTENSION}"]

                # restapi/ folder
                if (self.project_path / f"{self.project_name}-pom/{self.project_name}-service/src/main/java/{self.library_name}/restapi/{dep_cap}{JAVA_EXTENSION}").exists():
                    include_list += [f"{self.library_name}/restapi/{dep_cap}{JAVA_EXTENSION}"]


        for depenpencie in split.program_dependencies[sub_project] :
            include_list += [f"{self.library_name}/{depenpencie.replace(".","/")}{JAVA_EXTENSION}"]


        # set includes
        includes = get_or_create(config, "includes", name_space)
        includes.clear()
        for include in include_list:
            ET.SubElement(includes, "include").text = include

    def __split_dao(self, file_path : Path, split : Split):
        logger.info(f"Splitting Register DAO : {file_path.as_posix()}.")
        self._rewrite_register_dao(file_path,split)


    def __unsplit_dao(self, file_path : Path) -> bool:
        logger.info(f"Un-Splitting Register DAO : {file_path.as_posix()}.")
        nosplit_register_path : Path = file_path.with_suffix(".nosplit")  

        if not file_path.exists() and not nosplit_register_path.exists():
            logger.error(f"Can't find neither {file_path} nor {nosplit_register_path}")
            return False
        if not file_path.exists() :
            logger.error(f"Can't find {file_path}.")
            return False
        if not nosplit_register_path.exists() :
            logger.error(f"Can't find {nosplit_register_path}.")
            return False
        file_path.unlink()
        try : 
            nosplit_register_path.replace(file_path)
        except Exception as exception: 
            raise ImpossibleToChangeFilneNameException(exception)
        
        return True
    
    def __update_split_dao(self, file_path : Path, split : Split):
        logger.info(f"Updatiing split on Register DAO : {file_path.as_posix()}.")
        self._rewrite_register_dao(file_path,split)



