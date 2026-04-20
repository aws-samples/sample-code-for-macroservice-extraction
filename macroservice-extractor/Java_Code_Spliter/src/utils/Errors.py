class ImpossibleToChangeFilneNameException(Exception):
    pass

class ImpossibleToFindSplitFilesException(Exception):
    pass

class NoCurrentSplitException(Exception):
    pass

class InvalidEntryPointException(Exception):
    def __init__(self, entrypoint: str):
        self.message = f"The entrypoint {entrypoint} is invalid."
        super().__init__(self.message)
        
class MissingEntrypointInputException(Exception):
    """Custom exception for argument parsing errors"""
    def __init__(self, missing_args: list[str] | None = None, arg : str | None = None, short_arg : str | None = None):
        if missing_args is None :
            if arg is None : 
                 message = f"One required input argument is missing."
            elif short_arg is None : 
                message = f"Input argument {arg} is missing."
            else :
                message = f"Input argument {arg} ({short_arg}) is missing."
        else : 
            message = f"Required input arguments are missing: {', '.join(missing_args)}"
        super().__init__(message)

class ModulePathException(Exception):
    def __init__(self, module: str):
        self.message = f"Path for {module} was not found ."
        super().__init__(self.message)

class FileOrFolderNotFoundException(Exception):
    def __init__(self, folder_file: str):
        self.message = f"Program was seaching for {folder_file}, but it was not found ."
        super().__init__(self.message)

class CantOpenFileException(Exception):
    def __init__(self, folder_file: str):
        self.message =  f"Impossible to open {folder_file}"
        super().__init__(self.message)

class InvalidConfigurationException(Exception):
    def __init__(self, config_item: str):
        self.message = f"Invalid configuration: {config_item}"
        super().__init__(self.message)

class MissingGrooviesPathException(Exception):
    def __init__(self):
        self.message = "Groovies path must be set before splitting"
        super().__init__(self.message)

class InvalidCsvFormatException(Exception):
    def __init__(self, file_path: str):
        self.message = f"Invalid CSV format in file: {file_path}"
        super().__init__(self.message)

class InvalidXmlFileException(Exception):
    def __init__(self, file_path: str):
        self.message = f"Invalid or corrupted XML file: {file_path}"
        super().__init__(self.message)

class FileStateAccessException(Exception):
    def __init__(self, file_path: str):
        self.message = f"Unable to access file state for: {file_path}"
        super().__init__(self.message)