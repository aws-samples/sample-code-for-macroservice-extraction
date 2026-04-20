import csv
import os
import customtkinter as tk

from utils.Buttons import CustomButton
from utils.Enums import Pages

from controller.Controller import Controller
from utils.Errors import InvalidCsvFormatException

class CommonPage(tk.CTkFrame):
    controller : Controller
    project_common_csv_file :str = ""

    def __init__(self, parent, controller : Controller, width=800, height=120, **kwargs):
        tk.CTkFrame.__init__(self, parent)
        self.controller = controller

        self.load_common()

        # List of common program
        tk.CTkLabel(self, text="List of Common Program:").grid(row=0, column=0, padx=10, pady=5, sticky="nw")

        # Create a frame for the text and scrollbar
        self.common_list_frame = tk.CTkFrame(self)
        self.common_list_frame.grid(row=1, column=0, padx=10, pady=5, columnspan=3)

        # Create the text widget
        self.common_entry = tk.CTkTextbox(self.common_list_frame, width=width, height=height)
        self.common_entry.insert(tk.END, "\n".join(sorted(self.controller.common_set)) )
        self.common_entry.pack(side="left", fill="both", padx=10, pady=5, expand=True)

        buttons_common = tk.CTkFrame(self, fg_color="transparent")
        buttons_common.grid(row=2, column=2, padx=10, pady=5)
        CustomButton(buttons_common, text="Save", command=lambda: self.save_common_and_back()).pack(side=tk.LEFT, padx=5)
        
        buttons_go_back = tk.CTkFrame(self, fg_color="transparent")
        buttons_go_back.grid(row=2, column=3, padx=10, pady=5)
        CustomButton(buttons_go_back, text="Cancel", command=lambda: self.controller.show_frame(Pages.ProjectSettingPage)).pack(side=tk.LEFT, padx=5) 

    def save_common_and_back(self):
        self.save_common()
        self.controller.show_frame(Pages.ProjectSettingPage) 

    def save_common(self):
        project_common_csv_file = self.controller.workspace_path / "common_program.csv"
        self.controller.common_set = set(item[0] for item in self.controller.convert_to_list(self, self.common_entry)) 
        if not self.controller.project_config_folder.exists():
            self.controller.project_config_folder.mkdir(parents=True) 

        with open(project_common_csv_file, "w+", newline='') as open_file:
            csv.writer(open_file).writerows([[item] for item in self.controller.common_set]) 

    def load_common(self):
        project_common_csv_file = self.controller.workspace_path / "common_program.csv"
        if not project_common_csv_file.exists(): 
            return
        with open(project_common_csv_file, "r") as open_file:
            try:
                self.controller.common_set = set("".join(row) for row in csv.reader(open_file)) 
            except Exception as e:
                print("Invalid csv , common files wont be loaded.")
                return
