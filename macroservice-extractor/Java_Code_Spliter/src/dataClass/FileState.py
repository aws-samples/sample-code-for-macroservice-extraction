
from dataclasses import dataclass


@dataclass
class FileState:
    mtime: float
    size: int
    partial_hash: str