from dataclasses import dataclass
from typing import Optional, List
from enum import Enum, auto
from utils.Logger import get_logger

logger = get_logger("ImportPathParser")

class ParseState(Enum):
    START = auto()
    PARSING_PATH = auto()
    PARSING_EXTENSIONS = auto()
    COMPLETE = auto()
    ERROR = auto()

@dataclass
class ParsedPath:
    path: Optional[str]
    extensions: List[str]
    is_file: bool
    all_files_in: bool
    
    @classmethod
    def invalid(cls) -> 'ParsedPath':
        return cls(None, [], False, False)
    
    @property
    def extension(self) -> Optional[str]:
        """Backward compatibility - returns first extension or None"""
        return self.extensions[0] if self.extensions else None

class ImportPathStateMachine:
    
    def __init__(self):
        self.state = ParseState.START
        self.path_part = ""
        self.extensions = []
        self.is_file = False
        self.all_files_in = False
        self.error_message = ""
    
    def parse(self, import_name: str) -> ParsedPath:
        """Parse import path using state machine"""
        self._reset()
        
        if not import_name:
            return ParsedPath.invalid()
        
        # Split by dots to separate path from extensions
        parts = import_name.split(".")
        
        if len(parts) == 1:
            # No extensions - it's a folder pattern
            return self._parse_folder_pattern(parts[0])
        else:
            # Has extensions - it's a file pattern
            return self._parse_file_pattern(parts[0], parts[1:])
    
    def _reset(self):
        """Reset state machine for new parsing"""
        self.state = ParseState.START
        self.path_part = ""
        self.extensions = []
        self.is_file = False
        self.all_files_in = False
        self.error_message = ""
    
    def _parse_folder_pattern(self, path: str) -> ParsedPath:
        """Parse folder patterns like 'path/**' or 'path/*'"""
        self.state = ParseState.PARSING_PATH
        self.is_file = False
        
        if "**" in path:
            return self._handle_double_wildcard_folder(path)
        elif "*" in path:
            return self._handle_single_wildcard_folder(path)
        else:
            # Simple folder path
            self.state = ParseState.COMPLETE
            return ParsedPath(path, [], False, False)
    
    def _parse_file_pattern(self, path: str, extensions: List[str]) -> ParsedPath:
        """Parse file patterns like 'path/*.ext1.ext2' or 'path/**/*.ext1.ext2'"""
        self.state = ParseState.PARSING_PATH
        self.is_file = True
        self.extensions = extensions
        
        if "**" in path:
            return self._handle_double_wildcard_file(path)
        elif "*" in path:
            return self._handle_single_wildcard_file(path)
        else:
            # Simple file path
            self.state = ParseState.COMPLETE
            return ParsedPath(path, extensions, True, False)
    
    def _handle_double_wildcard_folder(self, path: str) -> ParsedPath:
        """Handle folder patterns with ** like 'path/**'"""
        parts = path.split("**")
        
        if len(parts) > 2:
            return self._error("Multiple ** not supported in folder patterns")
        
        base_path = parts[0]
        suffix = parts[1].replace("/", "").replace("\\", "") if len(parts) > 1 else ""
        
        if "*" in base_path or suffix:
            return self._error("Invalid ** folder pattern format")
        
        self.state = ParseState.COMPLETE
        return ParsedPath(base_path, [], False, True)
    
    def _handle_single_wildcard_folder(self, path: str) -> ParsedPath:
        """Handle folder patterns with * like 'path/*'"""
        parts = path.split("*")
        
        if len(parts) > 2:
            return self._error("Multiple * not supported in folder patterns")
        
        base_path = parts[0]
        suffix = parts[1].replace("/", "").replace("\\", "") if len(parts) > 1 else ""
        
        if suffix:
            return self._error("Invalid * folder pattern format")
        
        self.state = ParseState.COMPLETE
        return ParsedPath(base_path, [], False, True)
    
    def _handle_double_wildcard_file(self, path: str) -> ParsedPath:
        """Handle file patterns with ** like 'path/**/*'"""
        parts = path.split("**")
        
        if len(parts) > 2:
            return self._error("Multiple ** not supported in file patterns")
        
        base_path = parts[0]
        
        if "*" in base_path:
            return self._error("Invalid ** file pattern format")
        
        self.state = ParseState.COMPLETE
        return ParsedPath(base_path, self.extensions, True, True)
    
    def _handle_single_wildcard_file(self, path: str) -> ParsedPath:
        """Handle file patterns with * like 'path/*'"""
        parts = path.split("*")
        
        if len(parts) > 2:
            return self._error("Multiple * not supported in file patterns")
        
        base_path = parts[0]
        
        self.state = ParseState.COMPLETE
        return ParsedPath(base_path, self.extensions, True, True)
    
    def _error(self, message: str) -> ParsedPath:
        """Handle error state"""
        self.state = ParseState.ERROR
        self.error_message = message
        logger.error(f"ImportPath parsing error: {message}")
        return ParsedPath.invalid()

class ImportPathParser:
    """Main parser class that uses the state machine"""
    
    def __init__(self):
        self.state_machine = ImportPathStateMachine()
    
    def parse(self, import_name: str) -> ParsedPath:
        """Parse import path and return structured result"""
        return self.state_machine.parse(import_name)
    
    def parse_legacy(self, import_name: str) -> tuple[Optional[str], Optional[str], bool, bool]:
        """Legacy interface for backward compatibility"""
        result = self.parse(import_name)
        return result.path, result.extension, result.is_file, result.all_files_in