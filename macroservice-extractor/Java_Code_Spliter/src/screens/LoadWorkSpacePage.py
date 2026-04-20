
from pathlib import Path
import customtkinter as tk
from customtkinter import filedialog
from utils.Buttons import CustomButton
from utils.Enums import Pages
from CTkMessagebox  import CTkMessagebox as messagebox
from controller.Controller import Controller


class LoadWorkSpacePage(tk.CTkFrame):
    controller : Controller  
    workspace_folder_entry : tk.CTkEntry

    def __init__(self, parent, controller : Controller):
        tk.CTkFrame.__init__(self, parent)
        self.controller = controller

        # Project Folder path
        tk.CTkLabel(self, text="WorkSpace Folder Path:").grid(row=0, column=0, padx=10, pady=5, sticky="w")
        self.workspace_folder_entry : tk.CTkEntry = tk.CTkEntry(self, width=600)
        self.workspace_folder_entry.insert(0, str(controller.workspace_path))
        self.workspace_folder_entry.grid(row=0, column=1, padx=10, pady=5, columnspan=2, sticky="ew")
        CustomButton(self, text="Browse", command=lambda: self.browse_workspace_folder()).grid(row=0, column=3, padx=10, pady=5)
        self.workspace_folder_entry.columnconfigure(0, weight=1)
        self.workspace_folder_entry.columnconfigure(1, weight=1)

        tk.CTkLabel(self, text="Dependencies Bluage csv Path :").grid(row=1, column=0, padx=10, pady=5, sticky="w")
        self.csv_file_entry : tk.CTkEntry = tk.CTkEntry(self, width=600)
        self.csv_file_entry.insert(0, str(controller.csv_path))
        self.csv_file_entry.grid(row=1, column=1, padx=10, pady=5, columnspan=2, sticky="ew")
        CustomButton(self, text="Browse", command=lambda: self.browse_dependencies_file()).grid(row=1, column=3, padx=10, pady=5)
        self.csv_file_entry.columnconfigure(0, weight=1)
        self.csv_file_entry.columnconfigure(1, weight=1)


        buttons_common = tk.CTkFrame(self, fg_color="transparent")
        buttons_common.grid(row=3, column=3, padx=10, pady=5)
        CustomButton(buttons_common, text="Load", command=lambda: self.load_work_space(self.workspace_folder_entry.get(), self.csv_file_entry.get())).pack(side=tk.LEFT, padx=5)
        

    def browse_workspace_folder(self):
        project_path = filedialog.askdirectory()
        if project_path:
            self.workspace_folder_entry.delete(0, tk.END) 
            self.workspace_folder_entry.insert(0, project_path)
            
    def browse_dependencies_file(self):
        project_path = filedialog.askopenfilename()
        if project_path:
            self.csv_file_entry.delete(0, tk.END) 
            self.csv_file_entry.insert(0, project_path)

    def load_work_space(self, project_folder_entry : str, csv_file_entry :str ):
        project_path = Path(project_folder_entry)

        if not project_path.is_absolute():
            messagebox(
                title= "Process Failed", 
                message = "Invalid Path to create a folder.",
                icon="warning",  
                option_1="Ok" )
            return

        if not project_path.exists() :
            try :
                project_path.mkdir()
            except  Exception as exception : 
                messagebox(
                title= "Process Failed", 
                message = "Invalid Path to create a folder.",
                icon="warning",  
                option_1="Ok" )
                print(exception)
                return

        csv_file_path = Path(csv_file_entry)
        if not csv_file_path.exists() or not csv_file_path.is_file():
            messagebox(
                title= "Process Failed", 
                message = "Invalid Csv.",
                icon="warning",  
                option_1="Ok" )
            return


        self.controller.workspace_path = Path(project_folder_entry)
        self.controller.csv_path = Path(csv_file_entry)
        self.controller.update_spliter()
        self.controller.save_last_run()
        self.controller.show_frame(Pages.ProjectSettingPage)

