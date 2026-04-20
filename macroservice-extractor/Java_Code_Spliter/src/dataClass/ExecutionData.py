from dataclasses import dataclass
from pathlib import Path


@dataclass
class ExecutionData:
    workspace_path : str = ''
    project_name  : str = ''
    project_folder : str = ''
    library_name : str = ''
    csv_path : str = ''
    groovies_path : str = ''
