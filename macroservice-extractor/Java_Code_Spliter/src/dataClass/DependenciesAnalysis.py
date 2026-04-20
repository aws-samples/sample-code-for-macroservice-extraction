from dataclasses import dataclass, field
from .FileState import FileState

@dataclass
class DependenciesAnalysis:
    bluage_dependencies_dict : dict[str,set[str]] = field(default_factory=dict) # file (lower) -> its dependencies
    import_dependencies_dict : dict[str,set[str]] = field(default_factory=dict) # file -> its dependencies (if no issue in code, would be empty, was use for issues)
    cross_dependencies_imports_dict : dict[str,set[str]] = field(default_factory=dict) # file -> its dependencies
    circular_dependencies_imports_dict : dict[str, dict[str, set[str]]] = field(default_factory=dict) # file -> its dependencies
    program_module_dict : dict[str,str] = field(default_factory=dict) # file -> its module
    group_programs : dict[str,set[str]] = field(default_factory=dict) # group -> programs
    screen_dependencies :  dict[str,str] = field(default_factory=dict) 
    dao_dependencies : dict[str,set[str]]  = field(default_factory=dict)  # file -> Dao dependencies
    dao_classe : dict[str, set[str]]  = field(default_factory=dict)  # dao (file IDs) -> class path 
    groovies_dependencies : dict[str, set[str]] = field(default_factory=dict)  # groovie id -> dependencies
    # groovies_groovies : dict[str, set[str]] = field(default_factory=dict)  # groovie id -> groovies_ID
    groovies_names : dict[str, str] = field(default_factory=dict)  # groovie id -> full name
    file_states : dict[str, FileState] = field(default_factory=dict)  # relative_path -> file state

