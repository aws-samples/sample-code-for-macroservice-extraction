
import os
from pathlib import Path
import customtkinter as tk
from customtkinter import filedialog
from CTkMessagebox  import CTkMessagebox as messagebox

from utils.Buttons import CustomButton
from utils.Enums import Pages
from controller.Controller import Controller

class ProjectSettingPage(tk.CTkFrame):
    project_name_entry: tk.CTkEntry
    project_folder_entry: tk.CTkEntry
    library_name_entry: tk.CTkEntry
    groovies_path_entry: tk.CTkEntry

    controller : Controller

    def __init__(self, parent, controller : Controller):
        tk.CTkFrame.__init__(self, parent)
        self.controller = controller

        # Project Name
        tk.CTkLabel(self, text="Project Name:").grid(row=0, column=0, padx=10, pady=5, sticky="w")
        self.project_name_entry = tk.CTkEntry(self, width=600)
        self.project_name_entry.insert(0, controller.project_name)
        self.project_name_entry.grid(row=0, column=1, padx=10, pady=5, columnspan=3, sticky="ew" )
        self.project_name_entry.columnconfigure(0, weight=1)
        self.project_name_entry.columnconfigure(1, weight=1)
        self.project_name_entry.columnconfigure(2, weight=1)
        

        # Project Folder path
        tk.CTkLabel(self, text="Project Folder Path:").grid(row=1, column=0, padx=10, pady=5, sticky="w")
        self.project_folder_entry = tk.CTkEntry(self, width=600)
        self.project_folder_entry.insert(0, str(controller.project_path))
        self.project_folder_entry.grid(row=1, column=1, padx=10, pady=5, columnspan=3, sticky="ew")
        CustomButton(self, text="Browse", command=lambda: self.browse_project_folder()).grid(row=1, column=4, padx=10, pady=5)
        self.project_folder_entry.columnconfigure(0, weight=1)
        self.project_folder_entry.columnconfigure(1, weight=1)
        self.project_folder_entry.columnconfigure(2, weight=1)

        # Project Library Name
        tk.CTkLabel(self, text="Project Library Name:").grid(row=2, column=0, padx=10, pady=5, sticky="w")
        self.library_name_entry = tk.CTkEntry(self, width=600)
        self.library_name_entry.insert(0, controller.library_name)
        self.library_name_entry.grid(row=2, column=1, padx=10, pady=5, columnspan=3, sticky="ew")
        self.library_name_entry.columnconfigure(0, weight=1)
        self.library_name_entry.columnconfigure(1, weight=1)
        self.library_name_entry.columnconfigure(2, weight=1)

        # Groovies Path
        tk.CTkLabel(self, text="Groovies Path:").grid(row=3, column=0, padx=10, pady=5, sticky="w")
        self.groovies_path_entry = tk.CTkEntry(self, width=600)
        self.groovies_path_entry.insert(0, str(controller.groovies_path))
        self.groovies_path_entry.grid(row=3, column=1, padx=10, pady=5, columnspan=3, sticky="ew")
        CustomButton(self, text="Browse", command=lambda: self.browse_groovies_folder()).grid(row=3, column=4, padx=10, pady=5)
        self.groovies_path_entry.columnconfigure(0, weight=1)
        self.groovies_path_entry.columnconfigure(1, weight=1)
        self.groovies_path_entry.columnconfigure(2, weight=1)

        buttons_maven = tk.CTkFrame(self, fg_color="transparent")
        buttons_maven.grid(row=6, column=4, padx=10, pady=5)
        CustomButton(buttons_maven, text="Maven Split", command=lambda: self.next_screen(controller, self.project_folder_entry.get(), self.project_name_entry.get(), self.library_name_entry.get(), Pages.MavenSplitPage)).pack( 
            side=tk.LEFT, padx=5
        )

        buttons_copy = tk.CTkFrame(self, fg_color="transparent")
        buttons_copy.grid(row=7, column=4, padx=10, pady=5)
        CustomButton(buttons_copy, text="Copy Split", command=lambda: self.next_screen(controller, self.project_folder_entry.get(), self.project_name_entry.get(), self.library_name_entry.get(), Pages.CopySplitPage)).pack( 
            side=tk.LEFT, padx=5
        )

        buttons_common = tk.CTkFrame(self, fg_color="transparent")
        buttons_common.grid(row=6, column=3, padx=10, pady=10)
        CustomButton(buttons_common, text="Update Common Programs", command=lambda: self.controller.show_frame(Pages.CommonPage)).pack(side=tk.LEFT, padx=5) 

        buttons_common = tk.CTkFrame(self, fg_color="transparent")
        buttons_common.grid(row=6, column=0, padx=10, pady=10)
        CustomButton(buttons_common, text="Advanced settings", command=lambda: self.controller.show_frame(Pages.AdvancedPage)).pack(side=tk.LEFT, padx=5) 


    def browse_project_folder(self):
        project_path = filedialog.askdirectory()
        if project_path:
            self.project_folder_entry.delete(0, tk.END) 
            self.project_folder_entry.insert(0, project_path)

    def browse_groovies_folder(self):
        groovies_path = filedialog.askdirectory()
        if groovies_path:
            self.groovies_path_entry.delete(0, tk.END) 
            self.groovies_path_entry.insert(0, groovies_path)

    def next_screen(self, controller : Controller, project_path: str, project_name: str, library_name: str, page : Pages):
        # if not self.check_valid_project_folder(project_path, project_name):
        #     return
        controller.project_name = project_name
        controller.project_path = Path(project_path)
        controller.library_name = library_name
        controller.groovies_path = Path(self.groovies_path_entry.get()) if self.groovies_path_entry.get() else Path()
        groovies_path = controller.groovies_path
        controller.maven_spliter.update_project_name(project_name, controller.project_path, library_name, groovies_path)
        self.controller.save_last_run()
        controller.show_frame(page)

    def check_valid_project_folder(self, project_path: str, project_name: str):
        if not os.path.isdir(os.path.join(project_path, f"{project_name}-pom")):
            messagebox(
                title="Invalid Path", 
                message=f"The {project_name} Folder Path must contain the project folder `{project_name}-pom`.",
                icon="warning",
                option_1="Ok"
            )
            return False
        return True
