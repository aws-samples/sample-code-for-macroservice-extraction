import hashlib
from pathlib import Path
from typing import Optional, Tuple

from dataClass.FileState import FileState
from utils.Logger import get_logger
logger = get_logger("FileChangeDetector")

def get_partial_hash(filename: str, block_size: int = 8192) -> str:
    """Calculate hash of first and last blocks of file"""
    with open(filename, 'rb') as f:
        first_block = f.read(block_size)
        # Get file size
        f.seek(0, 2)
        file_size = f.tell()
        # Handle small files
        if file_size <= block_size * 2:
            return hashlib.sha256(first_block).hexdigest()
        # Read last block
        f.seek(-block_size, 2)
        last_block = f.read(block_size)
        return hashlib.sha256(first_block + last_block).hexdigest()

def get_file_state(file_path: Path) -> FileState:
    stat = file_path.stat()
    return FileState(
        mtime=stat.st_mtime,
        size=stat.st_size,
        partial_hash=get_partial_hash(str(file_path))
    )

def is_file_modified(file_path: Path, last_state: Optional[FileState]) -> Tuple[bool, Optional[FileState]] :
    """
    Check if file was modified by comparing current state with last state
    Returns True if modified, False if not modified
    """
    try:
        stat = file_path.stat()
        
        # If we don't have a previous state, consider it modified
        if last_state is None:
            current_state = get_file_state(file_path)
            return True, current_state

        # Fast check: compare size and mtime first (no I/O)
        if stat.st_size != last_state.size or stat.st_mtime != last_state.mtime:
            current_state = get_file_state(file_path)
            return True, current_state
        
        # File unchanged - return existing state
        return False, last_state

    except FileNotFoundError:
        # If file doesn't exist anymore, consider it modified
        return True, None
    except Exception as exception:
        logger.error(f"Error checking file {file_path}: {exception}")
        raise exception