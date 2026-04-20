import logging
from typing import  Optional, Set

class LoggerManager:
    _instance = None
    _loggers: Set[str] = set()
    _debug_enabled: bool = False

    def __new__(cls):
        if cls._instance is None:
            cls._instance = super(LoggerManager, cls).__new__(cls)
        return cls._instance

    @classmethod
    def register_logger(cls, logger_name: str):
        cls._loggers.add(logger_name)

    @classmethod
    def set_debug(cls, enabled: bool):
        cls._debug_enabled = enabled
        for logger_name in cls._loggers:
            logger = logging.getLogger(logger_name)
            if isinstance(logger, CustomLogger):
                if enabled:
                    logger.enable_debug()
                    logger.enable_warnings()
                else:
                    logger.disable_debug()
                    logger.disable_warnings()

    @classmethod
    def is_debug_enabled(cls) -> bool:
        return cls._debug_enabled

class LoggerFilter(logging.Filter):
    def __init__(self, filter_debug=False, filter_warning=False):
        super().__init__()
        self.filter_debug = filter_debug
        self.filter_warning = filter_warning

    def filter(self, record):
        if self.filter_debug and record.levelno == logging.DEBUG:
            return False
        if self.filter_warning and record.levelno == logging.WARNING:
            return False
        return True

class CustomLogger(logging.Logger):
    def __init__(self, name):
        super().__init__(name)
        self.log_filter = LoggerFilter()
        self.addFilter(self.log_filter)
        LoggerManager.register_logger(name)
        
        logging.basicConfig(
            level=logging.INFO,
            format='%(asctime)s - %(name)s - %(levelname)s - %(message)s',
            handlers=[
                logging.FileHandler('app.log'),
                logging.StreamHandler()
            ]
        )

        # Set initial debug state based on LoggerManager
        if not LoggerManager.is_debug_enabled():
            self.disable_warnings()
            self.disable_debug()

    def disable_warnings(self):
        self.log_filter.filter_warning = True

    def enable_warnings(self):
        self.log_filter.filter_warning = False

    def disable_debug(self):
        self.log_filter.filter_debug = True
        self.setLevel(logging.INFO)

    def enable_debug(self):
        self.log_filter.filter_debug = False
        self.setLevel(logging.DEBUG)

logging.setLoggerClass(CustomLogger)

def set_debug(new_debug_state: bool):
    LoggerManager.set_debug(new_debug_state)

def get_logger(name: Optional[str] = None) -> CustomLogger:
    logger = logging.getLogger(name)
    return logger  # type: ignore

    