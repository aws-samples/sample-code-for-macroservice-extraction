from dataclasses import dataclass
from pathlib import Path
from typing import Optional


@dataclass
class SplitConfig:
    action_type : Optional[str]
    project_config_path : Optional[Path]
    extraction_path : Optional[Path]
    split_csv_path : Optional[Path]
    daos_csv_path : Optional[Path]

    to_load_dependencies : bool = False
    in_debug : bool = False
    to_split_web : bool = False
    to_delete : bool = False


    @classmethod
    def from_dict(cls, data: dict) -> 'SplitConfig':
        # Validate and cast each field
        try:
            return cls(
                action_type = str(data['action_type']) if 'action_type' in data else None,
                project_config_path=Path(data['project_config_path']) if 'project_config_path' in data else None,
                extraction_path=Path(data['extraction_path']) if 'extraction_path' in data else None,
                split_csv_path=Path(data['split_csv_path']) if 'split_csv_path' in data else None,
                daos_csv_path=Path(data['daos_csv_path']) if 'daos_csv_path' in data else None,

                to_load_dependencies = False if 'to_load_dependencies' not in data else data['to_load_dependencies'],
                in_debug = False if 'in_debug' not in data else data['in_debug'],
                to_split_web = False if 'to_split_web' not in data  else data['to_split_web'],
                to_delete = False if 'to_delete' not in data  else data['to_delete'],
            )
        
        except (ValueError, KeyError) as e:
            raise ValueError(f"Invalid data format: {e}")