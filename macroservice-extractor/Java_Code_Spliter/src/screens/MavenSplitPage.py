import csv
from pathlib import Path
import re
import customtkinter as tk

from CTkMessagebox  import CTkMessagebox as messagebox

from controller.Controller import Controller
from utils.Buttons import CustomButton
from Spliter.MavenSpliter import MavenSpliter
from utils.Enums import Pages, SubProjects
from utils.Errors import ImpossibleToChangeFilneNameException, InvalidCsvFormatException

class MavenSplitPage(tk.CTkFrame):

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

        # Project Name
        tk.CTkLabel(self, text="Project Name:").grid(row=0, column=0, padx=10, pady=5, sticky="w")
        self.project_name_label = tk.CTkLabel(self, text=controller.project_name)
        self.project_name_label.grid(row=0, column=1, padx=10, pady=5, sticky="w", columnspan=2)

        # Project Folder path
        tk.CTkLabel(self, text="Project Folder Path:").grid(row=1, column=0, padx=10, pady=5, sticky="w")
        self.project_folder_label = tk.CTkLabel(self, text=str(controller.project_path))
        self.project_folder_label.grid(row=1, column=1, padx=10, pady=5, sticky="w", columnspan=2)

        # Test case Name
        tk.CTkLabel(self, text="Test Case Name:").grid(row=2, column=0, padx=10, pady=5, sticky="w")
        test_case_entry = tk.CTkEntry(self, width=451)
        test_case_entry.grid(row=2, column=1, padx=5, pady=5, sticky="w", columnspan=2)
        test_case_entry.columnconfigure(0, weight=1)
        test_case_entry.columnconfigure(1, weight=1)
    

        # List of words
        tk.CTkLabel(self, text="List of Entry Points:").grid(row=4, column=0, padx=10, pady=15, columnspan=3 ,  sticky="w")
        self.list_programs_entry = tk.CTkTextbox(self, height=300)
        self.list_programs_entry.grid(row=5, column=0, padx=10, pady=5, sticky="ew" , columnspan=3)
        self.list_programs_entry.columnconfigure(0, weight=1)
        self.list_programs_entry.columnconfigure(1, weight=1)
        # self.list_programs_entry.columnconfigure(2, weight=1)

        buttons_save_and_load = tk.CTkFrame(self, width=300 , fg_color="transparent")
        buttons_save_and_load.grid(row=2, column=2,  pady=5)
        CustomButton(buttons_save_and_load, text="Save Config", command=lambda: self.save_split_config(test_case_entry.get())).pack(side=tk.LEFT, padx=10)
        CustomButton(buttons_save_and_load, text="Load Config", command=lambda: self.load_split_config(test_case_entry.get())).pack(side=tk.LEFT, padx=10)


        self.skip_dependencies = tk.BooleanVar()
        # checkbox for skipping dependency
        self.checkbox_dependency_definition =  tk.CTkFrame(self, fg_color="transparent")
        self.checkbox_dependency_definition.grid(row=6, column=0, padx=10, pady=10)
        self.checkbox_dependency = tk.CTkCheckBox(self.checkbox_dependency_definition, text='Skip dependencies ?',variable=self.skip_dependencies, onvalue=True, offvalue=False ).pack(side=tk.LEFT, padx=5)

        # Buttons
        buttons_split = tk.CTkFrame(self, fg_color="transparent")
        buttons_split.grid(row=6, column=1, columnspan=3, pady=10 )
        CustomButton(buttons_split, text="Split", command=lambda: self.split_build(self.list_programs_entry, controller.maven_spliter, self.skip_dependencies.get())).pack(side=tk.LEFT, padx=5)
        
        CustomButton(buttons_split, text="Un-Split", command=lambda: self.unsplit(controller.maven_spliter)).pack(side=tk.LEFT, padx=5)

        CustomButton(buttons_split, text="Update Split", command=lambda: self.update_split(self.list_programs_entry, controller.maven_spliter, self.skip_dependencies.get()) ).pack(side=tk.LEFT, padx=5)

        buttons_go_back = tk.CTkFrame(self, fg_color="transparent")
        buttons_go_back.grid(row=7, column=2, padx=10, pady=5)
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
                raise InvalidCsvFormatException(str(csv_path)) from e
            
    def update_screen(self, controller:Controller):
        # pass field from one screen to the other
        self.project_name_label.configure(text=controller.project_name) 
        self.project_folder_label.configure(text=str(controller.project_path)) 

    def update_split(self, list_programs: tk.CTkTextbox, spliter: MavenSpliter, skip_dependencies = False ):

        is_split = spliter.check_split( self.subs_project )

        
        if not is_split:
            messagebox(
                title="User Error", 
                message="It seems you dont have a split in this project, please make sure to run a split before updating it.",
                icon="warning",  
                option_1="Ok" )
            return
    

        programs = [p for p in re.split(r"\s", re.sub(r"\s+", " ", list_programs.get("1.0", tk.END))) if p.strip()]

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
            is_success = spliter.update_split(self.subs_project, set(programs), skip_dependencies, self.controller.common_set)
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

    def split_build(self, list_programs: tk.CTkTextbox, spliter: MavenSpliter, skip_dependencies = False):

        programs = [p for p in re.split(r"\s", re.sub(r"\s+", " ", list_programs.get("1.0", tk.END))) if p.strip()]

        if not programs:
            messagebox(
                title ="Invalid Entry Points", 
                message = "You must provide at least one entry program.",
                icon="warning",  
                option_1="Ok" )
            return

        self.controller.configure(cursor="watch")
        self.controller.update()
    
       
        is_split = spliter.check_split(self.subs_project)
        
        if is_split:
            messagebox(
                title="User Error", 
                message="It seems you already have a split in this project, please make sure that everything is clean and unsplit.",
                icon="warning",  
                option_1="Ok" )
            return
            

        try :
            is_success = spliter.split_all(self.subs_project, set(programs), skip_dependencies, self.controller.common_set)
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

    def unsplit(self,  spliter: MavenSpliter):
        self.controller.configure(cursor="watch")
        self.controller.update()
        try :
            success = spliter.unsplit_all(self.subs_project )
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
        finally :
            self.controller.configure(cursor="")
        
        if success:
            messagebox(
                title="Process Completed", 
                message="Last split has been reversed succcessfuly.",
                icon="info",  
                option_1="Ok" )
                                
        else:
            messagebox(
                title="Process Failed",
                message="Reversing last Split failed, check console for errors.",
                icon="warning",  
                option_1="Ok" )

