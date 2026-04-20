from dataclasses import dataclass
from pathlib import Path
from typing import Optional
from utils.Errors import MissingEntrypointInputException


@dataclass
class ProjectConfig:
    """
    Read xml config file to know the project setting.
    """
    workspace_path : Path
    dependencies_bluage_path : Path
    project_name : str
    project_path : Path
    project_library_name : str
    sub_project_list : set[str]
    runtime_included : dict[str,set[str]]
    groovies_path : Optional[Path]
    dao_ids_included : list[str]


    @classmethod
    def from_dict(cls, data: dict) -> 'ProjectConfig':
        # Validate and cast each field
        try:
            runtime_included = dict()
            for values in data['runtime_included']:
                for key in values.keys():
                    runtime_included[key] = set(values[key])


            dao_ids_included = []
            if 'dao_ids_included' in data:
                dao_ids_included=list(data['dao_ids_included'])
            
            groovies_path = None
            if 'groovy_path' in data:
                groovies_path=Path(data['groovy_path'])

            return cls(
                workspace_path=Path(data['workspace_path']),
                dependencies_bluage_path=Path(data['dependencies_bluage_path']),
                project_name=str(data['project_name']),
                project_path=Path(data['project_path']),
                project_library_name=str(data['project_library_name']),
                sub_project_list=set(data['sub_project_list']),
                runtime_included=runtime_included,
                groovies_path=groovies_path,
                dao_ids_included=dao_ids_included,
            )
        
        except (ValueError, KeyError) as e:
            raise ValueError(f"Invalid data format: {e}")