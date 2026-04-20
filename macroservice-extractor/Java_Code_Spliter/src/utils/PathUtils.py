from pathlib import Path
from typing import Union

def normalize_path(path_input: Union[str, Path]) -> Path:
    """Convert string path to Path object, handling single/double backslashes."""
    return Path(path_input)

def ensure_absolute_path(path_input: Union[str, Path]) -> Path:
    """Convert to absolute path, resolving relative paths."""
    return Path(path_input).resolve()