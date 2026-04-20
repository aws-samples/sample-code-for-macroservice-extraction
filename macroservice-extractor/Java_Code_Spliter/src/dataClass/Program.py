from dataclasses import dataclass


@dataclass
class Program:
    file_name : str
    program_identifiers : set[str]
    program_identifier : str
