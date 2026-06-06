from pathlib import Path
import pickle
from typing import Optional

from dataClass.Program import Program
import os


class ProgramId():
    pickle_folder : Path 
    pickle_path : Path 
    id_program_dict : Optional[dict[str, Program]] = None

    def __init__(self, pickle_folder : Path, project_folder : Path, project_name : str, library_name : str , is_new : bool = False ):
        self.pickle_folder = pickle_folder
        self.pickle_path = pickle_folder / "program_id.pkl"
        if not is_new :
            self.load_id_program()

        # if dict does not  exists, we create it, can happen on the first run
        if self.id_program_dict is None :
            self.create_new_dictionnary(project_folder, project_name, library_name)

    def load_id_program(self ):
        if self.pickle_path.exists() : 
            with open(self.pickle_path, "rb") as file:
                self.id_program_dict = pickle.load(file)


    def save_id_program(self):
        if not self.pickle_folder.exists():
            self.pickle_folder.mkdir()
        self.pickle_path.write_bytes(pickle.dumps(self.id_program_dict))

    def create_new_dictionnary(self, project_folder : Path, project_name : str, library_name : str ):
        project_folder_program = project_folder / f"{project_name}-pom" / f"{project_name}-service" / "src" / "main" / "java" / f"{library_name}" / "program"

        id_program_dict = dict()
        for file in project_folder_program.iterdir():
            if file.is_dir() or ".java" not in file.name :
                continue
          
            file_name = file.name.replace(".java", "")
            program_identifier = ""
            with file.open(mode='r', errors="ignore") as open_file:
                lines = open_file.readlines()
                is_programIdentifiers = False 
                program_identifiers_lines = ""
                for line in lines:
                    # in case name are on multiple lines 
                    if "private static final Set<String> programIdentifiers" in line :
                        is_programIdentifiers = True
                    
                    if is_programIdentifiers :
                        program_identifiers_lines =  program_identifiers_lines + line

                    if ".collect(" in line :
                         is_programIdentifiers = False

                    if "private static final String programIdentifier" in line : 
                        seperated_line = line.split('"')
                        program_identifier = seperated_line[1]

            # knowning how to file is made, we can split the string to get all the program listed 
            seperated_program = program_identifiers_lines.replace('("', 'split_me_here').replace('")', 'split_me_here').replace("\r\n", " ").replace("\n", " ").replace("  ", " ").replace('", "', 'split_me_here' ).split("split_me_here")
            program_set = set()
            for position in range(1,len(seperated_program)-1):
                program_set.add(seperated_program[position].replace('"', "") )
            new_program = Program(  file_name=file_name ,program_identifier=program_identifier ,program_identifiers=program_set)
            for identifier in program_set :
                id_program_dict[identifier.upper()] = new_program

        self.id_program_dict = id_program_dict
        self.save_id_program()

    def update_entries_with_program_ids(self, programs:set[str] ) -> set[str] :

        # return a set of programs name updated with program id transform into their file name   
        return_set = set()
        for program in programs :
            return_set.add(self.update_entrie_with_program_id(program))
        return return_set

    def update_entrie_with_program_id(self, program:str ) -> str :
        # return a set of programs name updated with program id transform into their file name   
        if self.id_program_dict is not None and program.upper() in self.id_program_dict:
            return self.id_program_dict[program.upper()].file_name
        else :
            return program


           
