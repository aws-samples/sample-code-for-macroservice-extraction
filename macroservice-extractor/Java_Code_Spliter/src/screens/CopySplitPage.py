import csv
from pathlib import Path
import re
import customtkinter as tk

from CTkMessagebox  import CTkMessagebox as messagebox

from Spliter.FullCopySpliter import FullCopySpliter
from Spliter.Spliter import Spliter
from Spliter.SymbolicCopySpliter import SymbolicCopySpliter
from controller.Controller import Controller
from utils.Buttons import CustomButton
from utils.Enums import Pages, SubProjects
from utils.Errors import ImpossibleToChangeFilneNameException

class CopySplitPage(tk.CTkFrame):

    project_name_label: tk.CTkLabel
    project_folder_label: tk.CTkLabel
    controller : Controller 
    subs_project : set[str]

    def __init__(self, parent, controller : Controller):
        tk.CTkFrame.__init__(self, parent)
        self.controller = controller
        self.subs_project = {SubProjects.ENTITIES.value , SubProjects.SERVICE.value} 
        # Configure grid layout
        self.grid_columnconfigure(1, weight=1)
        self.grid_rowconfigure(3, weight=1)
        row_position=0 
        # Project Name
        tk.CTkLabel(self, text="Project Name:").grid(row=row_position, column=0, padx=10, pady=5, sticky="w")
        self.project_name_label = tk.CTkLabel(self, text=controller.project_name)
        self.project_name_label.grid(row=row_position, column=1, padx=10, pady=5, sticky="w", columnspan=2)

        # Project Folder path
        row_position += 1
        tk.CTkLabel(self, text="Project Folder Path:").grid(row=row_position, column=0, padx=10, pady=5, sticky="w")
        self.project_folder_label = tk.CTkLabel(self, text=str(controller.project_path))
        self.project_folder_label.grid(row=row_position, column=1, padx=10, pady=5, sticky="w", columnspan=2)

        # Test case Name
        row_position += 1
        tk.CTkLabel(self, text="Test Case Name:").grid(row=row_position, column=0, padx=10, pady=5, sticky="w")
        test_case_entry = tk.CTkEntry(self, width=451)
        test_case_entry.grid(row=row_position, column=1, padx=5, pady=5, sticky="w", columnspan=2)
        test_case_entry.columnconfigure(0, weight=1)
        test_case_entry.columnconfigure(1, weight=1)
    


        buttons_save_and_load = tk.CTkFrame(self, width=300 , fg_color="transparent")
        buttons_save_and_load.grid(row=row_position, column=2,  pady=5)
        CustomButton(buttons_save_and_load, text="Save Config", command=lambda: self.save_split_config(test_case_entry.get())).pack(side=tk.LEFT, padx=10)
        CustomButton(buttons_save_and_load, text="Load Config", command=lambda: self.load_split_config(test_case_entry.get())).pack(side=tk.LEFT, padx=10)


        row_position += 1
        # List of words
        row_position += 1
        tk.CTkLabel(self, text="List of Entry Points:").grid(row=row_position, column=0, padx=10, pady=15, columnspan=3 ,  sticky="w")
        self.list_programs_entry = tk.CTkTextbox(self, height=300)
        self.list_programs_entry.grid(row=row_position, column=0, padx=10, pady=5, sticky="ew" , columnspan=3)
        self.list_programs_entry.columnconfigure(0, weight=1)
        self.list_programs_entry.columnconfigure(1, weight=1)
        # self.list_programs_entry.columnconfigure(2, weight=1)

        self.skip_dependencies = tk.BooleanVar()
        # checkbox for skipping dependency
        row_position += 1
        self.checkbox_dependency_definition =  tk.CTkFrame(self, fg_color="transparent")
        self.checkbox_dependency_definition.grid(row=row_position, column=0, padx=10, pady=10, sticky="w")
        self.checkbox_dependency = tk.CTkCheckBox(self.checkbox_dependency_definition, text='Skip dependencies ?',variable=self.skip_dependencies, onvalue=True, offvalue=False ).pack(side=tk.LEFT, padx=5)

        # Buttons
        buttons_split = tk.CTkFrame(self, fg_color="transparent")
        buttons_split.grid(row=row_position, column=2, columnspan=3, pady=10 )
        CustomButton(buttons_split, text="Split", command=lambda: self.split_build(self.list_programs_entry, self.skip_dependencies.get(), self.is_full_copy.get())).pack(side=tk.LEFT, padx=5)

        row_position += 1
        self.is_full_copy = tk.BooleanVar()
        self.checkbox_copy_type_definition =  tk.CTkFrame(self, fg_color="transparent")
        self.checkbox_copy_type_definition.grid(row=row_position, column=0, padx=10, pady=10, sticky="w")
        self.checkbox_copy_type = tk.CTkCheckBox(self.checkbox_copy_type_definition, text='Full Copy ?',variable=self.is_full_copy, onvalue=True, offvalue=False ).pack(side=tk.LEFT, padx=5)

        buttons_go_back = tk.CTkFrame(self, fg_color="transparent")
        buttons_go_back.grid(row=row_position, column=2, padx=10, pady=5)
        CustomButton(buttons_go_back, text="Back to project settings", command=lambda: controller.show_frame(Pages.ProjectSettingPage)).pack(side=tk.LEFT, padx=5, pady=15)


    def save_split_config(self, test_case_name:str):
        csv_folder : Path = self.controller.workspace_path / "CSV"
        csv_path : Path  = csv_folder /  f"{test_case_name}.csv"
        print(f"Saving Split Config : {csv_path}")
        self.list_programs = [[str(self.skip_dependencies.get())]]
        programs_list = self.controller.convert_to_list(self, self.list_programs_entry)
        self.list_programs.extend([[item[0]] for item in programs_list])
        if not csv_folder.exists(): 
            csv_folder.mkdir() 

        with open(csv_path, "w+", newline='') as open_file:
            csv.writer(open_file).writerows(self.list_programs) 

    def load_split_config(self, test_case_name: str):

        csv_folder : Path  = self.controller.workspace_path / "CSV"
        csv_path  : Path  = csv_folder /  f"{test_case_name}.csv"

        if not csv_path.exists():
            return
        with open(csv_path, "r") as open_file:
            print(f"Loading Split Config : {csv_path}")
            try:
                list_retreive = ["".join(row) for row in csv.reader(open_file)] 
                if list_retreive[0].lower() in ['false', 'true'] :
                    self.skip_dependencies.set(list_retreive[0].lower() == 'true')
                    self.list_programs = list_retreive[1:]
                else :
                    self.list_programs = list_retreive

                self.list_programs_entry.delete('1.0', tk.END)
                self.list_programs_entry.insert(tk.END, "\n".join(self.list_programs) )
            except Exception as e:
                from utils.Errors import InvalidCsvFormatException
                raise InvalidCsvFormatException(str(csv_path)) from e
            
    def update_screen(self, controller:Controller):
        # pass field from one screen to the other
        self.project_name_label.configure(text=controller.project_name) 
        self.project_folder_label.configure(text=str(controller.project_path)) 

    def split_build(self, list_programs: tk.CTkTextbox, skip_dependencies: bool, is_full_copy: bool ):

        programs = [p for p in re.split(r"\s", re.sub(r"\s+", " ", list_programs.get("1.0", tk.END))) if p.strip()]
        
        # Validate groovies_path is set
        if not self.controller.groovies_path or not self.controller.groovies_path.exists():
            messagebox(
                title="Missing Groovies Path", 
                message="Groovies path must be set in Project Settings before splitting.",
                icon="warning",  
                option_1="Ok"
            )
            return
        
        # Get extraction path from user input or use default
        new_project_path = self.controller.workspace_path / "split_output"


        copy_spliter : Spliter
        if is_full_copy :
            copy_spliter = FullCopySpliter(
                self.controller.workspace_path, 
                self.controller.csv_path,
                self.controller.project_name, 
                self.controller.project_path,
                self.controller.groovies_path,
                self.controller.library_name,
                to_split_screen = True #TODO
                )
        else : 
            copy_spliter = SymbolicCopySpliter(
                self.controller.workspace_path, 
                self.controller.csv_path,
                self.controller.project_name, 
                self.controller.project_path,
                self.controller.groovies_path,
                self.controller.library_name,
                to_split_screen = True #TODO
                )
            
        if not programs:
            messagebox(
                title ="Invalid Entry Points", 
                message = "You must provide at least one entry program.",
                icon="warning",  
                option_1="Ok" )
            return

        self.controller.configure(cursor="watch")
        self.controller.update()


        try :
            copy_spliter.split_all(self.subs_project, set(programs), new_project_path, skip_dependencies, self.controller.common_set)
            is_success = True  # Assume success if no exception thrown

        except ImpossibleToChangeFilneNameException as exception :
            messagebox(
                title = "User Error", 
                message="It seems you did not close all config file, please make sure every pom and java script file are close when running the app.",
                icon="warning",  
                option_1="Ok" )
            return
        except Exception as exception :
            messagebox(
                title="A unknow exception has happened", 
                message="Please check the log for more information.",
                icon="warning",  
                option_1="Ok" )
            raise exception
        finally: 
            self.controller.configure(cursor="")

        if is_success:
            messagebox(
                title = "Process Completed", 
                message = "Split finished.",
                icon="info",  
                option_1="Ok" )
        else:
            messagebox(
                title= "Process Failed", 
                message = "Split failed, check console for errors.",
                icon="warning",  
                option_1="Ok" )

