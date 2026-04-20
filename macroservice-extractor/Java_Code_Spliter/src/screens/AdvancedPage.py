
from pathlib import Path

import customtkinter as tk

from utils.Buttons import CustomButton
from utils.Enums import Pages
from controller.Controller import Controller

class AdvancedPage(tk.CTkFrame ):
    def __init__(self, parent, controller : Controller):
        tk.CTkFrame.__init__(self, parent)
        self.controller = controller

        buttons_go_back = tk.CTkFrame(self, fg_color="transparent")
        buttons_go_back.grid(row=1, column=1, padx=10, pady=5)
        CustomButton(buttons_go_back, text="Back to project settings", command=lambda: controller.show_frame(Pages.ProjectSettingPage)).pack(side=tk.LEFT, padx=5, pady=15)

        buttons_split = tk.CTkFrame(self, fg_color="transparent")
        buttons_split.grid(row=0, column=0, columnspan=3, pady=10 )
        CustomButton(buttons_split, text="update program id", command=lambda: self.update_program_id(Path(controller.project_path), controller.project_name, controller.library_name ) ).pack(side=tk.LEFT, padx=5)
        

    
    def update_program_id(self,  project_folder : Path, project_name : str, library_name : str ):
        pass
        # self.controller.program_id.create_new_dictionnary(project_folder, project_name, library_name)
