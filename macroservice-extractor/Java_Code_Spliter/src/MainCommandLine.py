import sys
from pathlib import Path

from ProgramId import ProgramId

sys.path.append(str(Path(__file__).parent))
sys.path.append(str(Path(__file__).parent.parent))

import argparse
from contextlib import redirect_stderr
import csv
from dataclasses import dataclass
from io import StringIO
import shutil
from typing import Callable, Optional

from DependenciesAnalyser import DependenciesAnalyser
from Spliter.SymbolicCopySpliter import SymbolicCopySpliter
from Spliter.MavenSpliter import MavenSpliter
from Spliter.FullCopySpliter import FullCopySpliter
from Spliter.SubmoduleSpliter import SubmoduleSpliter
from dataClass.ProjectConfig import ProjectConfig
from dataClass.SplitConfig import SplitConfig
from utils.Errors import FileOrFolderNotFoundException, ImpossibleToChangeFilneNameException, InvalidEntryPointException, MissingEntrypointInputException
from utils.Logger import get_logger, set_debug
import yaml

logger = get_logger("Split Command Line")


@dataclass
class InputArgs:
    action_type : str
    project_config_path : Path
    csv : Optional[Path]
    extraction_path : Optional[Path]
    to_delete : bool
    daos : Optional[Path]
    to_split_web : bool
    in_debug : bool
    load_dependencies : bool

    @classmethod
    def from_args(cls):
        parser = argparse.ArgumentParser()
        parser.add_argument('-t','--type',  type=str, required=False, help="Type of action : split ; unsplit ; update_split ; analyse")
        parser.add_argument('-c', '--config',  type=Path, required=False, help="Path of the project config file (yml) for the project to use.")
        parser.add_argument('--csv', default=None,  type=Path, required=False, help="Path for the csv containing the information to do the split.")
        parser.add_argument('-e', '--extraction_path', default=None, type=Path, required=False, help="Path where the new split project will be created.")
        parser.add_argument('-d', '--delete', default=None, action='store_true',  help='Delete Folder if needed.')
        parser.add_argument('--daos', default=None,  type=Path, required=False, help="Path for the csv containing the daos that most be added because the split.")
        parser.add_argument('--web',  action='store_true', required=False, help="Option to split the web part too.") 
        parser.add_argument('--debug',  action='store_true', required=False, help="Debug will show more information in the console logs.") 
        parser.add_argument('-l', '--load_dependencies',  action='store_true', required=False, help="Using the split csv, Will load more program using bluage dependency csv.") 
        parser.add_argument('-s', '--split_config', default=None,  type=Path, required=False, help="Alternative of the command line, you can set most of the setting in the yml file. Any command will overwrite the config.")

    # Capture parser error output
        with StringIO() as buf, redirect_stderr(buf):
            try:
                args = parser.parse_args()
            except SystemExit:
                # Extract missing arguments using parser's argument names
                missing_args = []
                for action in parser._actions:
                    if action.required and not any(opt in sys.argv for opt in action.option_strings):
                        missing_args.append(action.option_strings[0])
                raise MissingEntrypointInputException(list(missing_args))
        
        if args.split_config is None : 
            if args.type is None : 
                raise MissingEntrypointInputException(["type"])

            if args.type.lower() not in actions.keys():
                raise InvalidEntryPointException("type")

            if args.config is None : 
                raise MissingEntrypointInputException(["config"])
            
            if  not Path(args.config).exists()  :
                raise InvalidEntryPointException("config")
        
            return cls(
                action_type=args.type.lower(),
                project_config_path=args.config,
                csv=args.csv,
                extraction_path=args.extraction_path,
                to_delete=args.delete,
                daos=args.daos,
                to_split_web=args.web,
                in_debug=args.debug,
                load_dependencies = args.load_dependencies
            )
        
        split_config : SplitConfig  = read_split_config(args.split_config)
        if not split_config.action_type:
            raise MissingEntrypointInputException( arg = "action_type", short_arg = "-t")

        action_type : str = args.type.strip().lower() if args.type is not None else split_config.action_type.strip().lower()
        if action_type not in actions.keys():
                raise InvalidEntryPointException("type")

        project_config_path  = args.config if args.config is not None else split_config.project_config_path 
        if not project_config_path or not project_config_path.exists()  :
                raise InvalidEntryPointException("config")

        return cls(
            action_type=action_type,
            project_config_path=project_config_path,
            csv=args.csv if args.csv is not None else split_config.split_csv_path,
            extraction_path=args.extraction_path if args.extraction_path is not None else split_config.extraction_path,
            to_delete=args.delete if args.delete is True else split_config.to_delete, # can be only force true
            daos=args.daos if args.daos is not None else split_config.daos_csv_path,
            to_split_web=args.web if args.web is True else split_config.to_split_web, # can be only force true
            in_debug=args.debug if args.debug is True else split_config.in_debug, # can be only force true
            load_dependencies = args.load_dependencies if args.load_dependencies is True else split_config.to_load_dependencies # can be only force true
        )

        
def read_split_config(file_path: Path) -> SplitConfig:
    if not file_path.exists():
        raise FileOrFolderNotFoundException(file_path.as_posix())
    logger.info(f"Loading Split Config : {file_path}")
    with open(file_path, 'r') as file:
        data = yaml.safe_load(file)
    return SplitConfig.from_dict(data)


def read_project_config(file_path: Path) -> ProjectConfig:
    if not file_path.exists():
        raise FileOrFolderNotFoundException(file_path.as_posix())
    logger.info(f"Loading Project Config : {file_path}")
    with open(file_path, 'r') as file:
        data = yaml.safe_load(file)
    return ProjectConfig.from_dict(data)

def read_program_csv(file_path: Path) -> list[str]:
    if not file_path.exists():
        logger.error(f"File not found: {file_path}.")
        raise FileOrFolderNotFoundException(file_path.as_posix())

    with open(file_path, "r") as open_file:
        logger.info(f"Loading Split Config : {file_path}")
        programs = ["".join(row).strip().upper() for row in csv.reader(open_file)] 

    return  programs

def read_DAOs_csv(file_path: Path) -> set[str]:
    if not file_path.exists():
        logger.error(f"File not found: {file_path}.")
        raise FileOrFolderNotFoundException(file_path.as_posix())

    with open(file_path, "r") as open_file:
        logger.info(f"Loading Split Config : {file_path}")

        list_retreive = ["".join(row) for row in csv.reader(open_file)] 
    return  set(list_retreive)


def split(input_args:InputArgs): 
    if input_args.csv is None  :
        logger.error("--csv is needed to split the code.")
        raise MissingEntrypointInputException(arg="--csv")
    
    if not input_args.csv.exists():
        logger.error("--csv does not exists.")
        raise FileOrFolderNotFoundException(input_args.csv.as_posix())
        
    config: ProjectConfig = read_project_config(input_args.project_config_path)
    programs  = read_program_csv(input_args.csv)

    daos = set()
    if input_args.daos is not None :
        daos = read_DAOs_csv(input_args.daos)
    if config.groovies_path is None :
        raise MissingEntrypointInputException(["groovy_path"])

    daos.update(set(config.dao_ids_included))
    spliter = MavenSpliter(config.workspace_path , config.dependencies_bluage_path  , config.project_name, config.project_path, config.groovies_path, config.project_library_name, config.sub_project_list, input_args.to_split_web, config.runtime_included, daos)
    spliter.split_all(config.sub_project_list, set(programs), not input_args.load_dependencies )

def unSplit(input_args:InputArgs): 
    config: ProjectConfig = read_project_config(input_args.project_config_path)
    if config.groovies_path is None :
        raise MissingEntrypointInputException(["groovy_path"])
    spliter : MavenSpliter = MavenSpliter(config.workspace_path , config.dependencies_bluage_path  , config.project_name, config.project_path, config.groovies_path, config.project_library_name, config.sub_project_list, input_args.to_split_web, config.runtime_included)
    spliter.unsplit_all(config.sub_project_list)

def update_split(input_args:InputArgs):
    if input_args.csv is None :
        logger.error("Input --csv is needed to update the split.")
        raise MissingEntrypointInputException(arg="--csv") 
    
    if  not input_args.csv.exists():
        logger.error("--csv does not exists.")
        raise FileOrFolderNotFoundException(input_args.csv.as_posix())

    config: ProjectConfig = read_project_config(input_args.project_config_path)
    programs  = read_program_csv(input_args.csv)
    daos : set = set()
    if input_args.daos is not None :
        daos = read_DAOs_csv(input_args.daos)

    if config.groovies_path is None :
        raise MissingEntrypointInputException(["groovy_path"])

    daos.update(set(config.dao_ids_included))
    spliter : MavenSpliter = MavenSpliter(config.workspace_path , config.dependencies_bluage_path  , config.project_name, config.project_path, config.groovies_path, config.project_library_name, config.sub_project_list, input_args.to_split_web, config.runtime_included, daos)
    spliter.update_split(config.sub_project_list, set(programs), not input_args.load_dependencies)

def analyse_java_project(input_args:InputArgs):
    config: ProjectConfig = read_project_config(input_args.project_config_path)
    if config.groovies_path is None :
        raise MissingEntrypointInputException(["groovy_path"])
    logger.info("Analysing Java project to find all project Id ...")
    program_id : ProgramId = ProgramId(config.workspace_path, config.project_path, config.project_name, config.project_library_name, True)
    program_id.save_id_program()

    logger.info("Analysing Java project using DependenciesAnalyser.py ...")
    dependencies_analyser = DependenciesAnalyser(config.project_path, config.groovies_path , config.project_library_name,  config.project_name, config.workspace_path , config.dependencies_bluage_path , set(config.sub_project_list))
    dependencies_analyser.update_full()
    

def split_copy(input_args:InputArgs):

    verify_input_split_copy(input_args)
    # assert to trick pylance that show error even if the verify raise error.
    assert input_args.csv is not None
    assert input_args.extraction_path is not None
    config: ProjectConfig = read_project_config(input_args.project_config_path)   
    if config.groovies_path is None :
        raise MissingEntrypointInputException(["groovy_path"])
    programs  = read_program_csv(input_args.csv)
    daos : set = set()
    if input_args.daos is not None :
        daos = read_DAOs_csv(input_args.daos)
    

    daos.update(set(config.dao_ids_included))
    copy_spliter : SymbolicCopySpliter = SymbolicCopySpliter(config.workspace_path , config.dependencies_bluage_path, config.project_name, config.project_path, config.groovies_path, config.project_library_name, config.sub_project_list, input_args.to_split_web, config.runtime_included, daos)
    copy_spliter.split_all(config.sub_project_list, set(programs), input_args.extraction_path, not input_args.load_dependencies )


def full_split_copy(input_args:InputArgs):

    verify_input_split_copy(input_args)
    # assert to trick pylance that show error even if the verify raise error.
    assert input_args.csv is not None
    assert input_args.extraction_path is not None
    
    config: ProjectConfig = read_project_config(input_args.project_config_path)
    if config.groovies_path is None :
        raise MissingEntrypointInputException(["groovy_path"])
    
    programs  = read_program_csv(input_args.csv)
    daos : set = set()
    if input_args.daos is not None :
        daos = read_DAOs_csv(input_args.daos)
    

    daos.update(set(config.dao_ids_included))
    copy_spliter : FullCopySpliter = FullCopySpliter(config.workspace_path , config.dependencies_bluage_path, config.project_name, config.project_path, config.groovies_path, config.project_library_name, config.sub_project_list, input_args.to_split_web, config.runtime_included, daos)
    copy_spliter.split_all(config.sub_project_list, set(programs), input_args.extraction_path, not input_args.load_dependencies )


def verify_input_split_copy(input_args:InputArgs):
    if input_args.extraction_path is None :
        logger.error("Input --extraction_path (-e) is needed to a split copy.")
        raise MissingEntrypointInputException(arg="--extraction_path",short_arg="(-e)")
    
    if input_args.extraction_path.exists():
        if input_args.to_delete:
            shutil.rmtree(input_args.extraction_path)
            logger.info(f"Old folder {input_args.extraction_path} was deleted to be able to create a new one.")
        else :
            logger.error(f"Old folder {input_args.extraction_path} already exists and is not supposed to be deleted.")
            raise ImpossibleToChangeFilneNameException
    if input_args.csv is None :
        logger.error("Input --csv is needed to update the split.")
        raise MissingEntrypointInputException(arg="--csv") 
    
    if  not input_args.csv.exists():
        logger.error("--csv does not exists.")
        raise FileOrFolderNotFoundException(input_args.csv.as_posix())
        



def submodule_split(input_args:InputArgs):
    verify_input_split_copy(input_args)
    # assert to trick pylance that show error even if the verify raise error.
    assert input_args.csv is not None
    assert input_args.extraction_path is not None

    config: ProjectConfig = read_project_config(input_args.project_config_path)
    if config.groovies_path is None :
        raise MissingEntrypointInputException(["groovy_path"])

    daos : set = set()
    if input_args.daos is not None :
        daos = read_DAOs_csv(input_args.daos)

    daos.update(set(config.dao_ids_included))
    spliter = SubmoduleSpliter(
        config.workspace_path, config.dependencies_bluage_path,
        config.project_name, config.project_path, config.groovies_path,
        config.project_library_name, domain_csv_path=input_args.csv,
        modules=config.sub_project_list, to_split_screen=input_args.to_split_web,
        runtime_included_dict=config.runtime_included, daos=daos,
        library_names=[config.project_library_name])
    spliter.split_all(config.sub_project_list, set(), input_args.extraction_path,
                      not input_args.load_dependencies)


def merge_split_copy():
    pass

actions:dict[str,Callable[[InputArgs],None]] = {"analyse":analyse_java_project, #British, French
                                                "analyze":analyse_java_project,
                                                "split_copy" : split_copy,
                                                "full_split_copy" : full_split_copy,
                                                "full_copy" : full_split_copy,
                                                "submodule_split" : submodule_split}

def main():
    input_args:InputArgs = InputArgs.from_args()
    set_debug(input_args.in_debug)
    try :
        actions[input_args.action_type](input_args)
    except Exception as exception :
        if input_args.in_debug :
            raise exception
        else : 
            logger.error("An exception happened during the process, for more detail please activate the debug mode.")

if __name__ == "__main__":
    main()

