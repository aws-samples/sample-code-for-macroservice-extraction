from pathlib import Path
import customtkinter as tk
from customtkinter import filedialog

from CTkMessagebox import CTkMessagebox as messagebox

from Spliter.SubmoduleSpliter import SubmoduleSpliter
from controller.Controller import Controller
from utils.Buttons import CustomButton
from utils.Enums import Pages, SubProjects


class SubmoduleSplitPage(tk.CTkFrame):

    project_name_label: tk.CTkLabel
    project_folder_label: tk.CTkLabel
    controller: Controller
    domain_csv_path: str
    subs_project: set[str]

    def __init__(self, parent, controller: Controller):
        tk.CTkFrame.__init__(self, parent)
        self.controller = controller
        self.domain_csv_path = ""
        self.subs_project = {SubProjects.ENTITIES.value, SubProjects.SERVICE.value}

        # Configure grid layout
        self.grid_columnconfigure(1, weight=1)
        self.grid_rowconfigure(5, weight=1)
        row_position = 0

        # Project Name
        tk.CTkLabel(self, text="Project Name:").grid(row=row_position, column=0, padx=10, pady=5, sticky="w")
        self.project_name_label = tk.CTkLabel(self, text=controller.project_name)
        self.project_name_label.grid(row=row_position, column=1, padx=10, pady=5, sticky="w", columnspan=2)

        # Project Folder Path
        row_position += 1
        tk.CTkLabel(self, text="Project Folder Path:").grid(row=row_position, column=0, padx=10, pady=5, sticky="w")
        self.project_folder_label = tk.CTkLabel(self, text=str(controller.project_path))
        self.project_folder_label.grid(row=row_position, column=1, padx=10, pady=5, sticky="w", columnspan=2)

        # Domain CSV file selector
        row_position += 1
        tk.CTkLabel(self, text="Domain CSV File:").grid(row=row_position, column=0, padx=10, pady=5, sticky="w")
        self.domain_csv_label = tk.CTkLabel(self, text="No file selected")
        self.domain_csv_label.grid(row=row_position, column=1, padx=10, pady=5, sticky="w")
        CustomButton(self, text="Browse CSV", command=self.browse_domain_csv).grid(row=row_position, column=2, padx=10, pady=5)

        # Extraction Path
        row_position += 1
        tk.CTkLabel(self, text="Extraction Path:").grid(row=row_position, column=0, padx=10, pady=5, sticky="w")
        self.extraction_path_entry = tk.CTkEntry(self, width=451)
        self.extraction_path_entry.grid(row=row_position, column=1, padx=5, pady=5, sticky="w")
        CustomButton(self, text="Browse Folder", command=self.browse_extraction_path).grid(row=row_position, column=2, padx=10, pady=5)

        # Split button
        row_position += 1
        buttons_split = tk.CTkFrame(self, fg_color="transparent")
        buttons_split.grid(row=row_position, column=0, columnspan=3, pady=10)
        CustomButton(buttons_split, text="Split", command=self.split_build).pack(side=tk.LEFT, padx=5)

        # Back button
        row_position += 1
        buttons_go_back = tk.CTkFrame(self, fg_color="transparent")
        buttons_go_back.grid(row=row_position, column=2, padx=10, pady=5)
        CustomButton(buttons_go_back, text="Back to project settings", command=lambda: controller.show_frame(Pages.ProjectSettingPage)).pack(side=tk.LEFT, padx=5, pady=15)

    def browse_domain_csv(self):
        csv_path = filedialog.askopenfilename(filetypes=[("CSV files", "*.csv"), ("All files", "*.*")])
        if csv_path:
            self.domain_csv_path = csv_path
            self.domain_csv_label.configure(text=csv_path)

    def browse_extraction_path(self):
        folder_path = filedialog.askdirectory()
        if folder_path:
            self.extraction_path_entry.delete(0, tk.END)
            self.extraction_path_entry.insert(0, folder_path)

    def update_screen(self, controller: Controller):
        self.project_name_label.configure(text=controller.project_name)
        self.project_folder_label.configure(text=str(controller.project_path))

    def split_build(self):
        # Validate domain CSV path
        if not self.domain_csv_path:
            messagebox(
                title="Missing Domain CSV",
                message="You must select a Domain CSV file before splitting.",
                icon="warning",
                option_1="Ok"
            )
            return

        # Validate extraction path
        extraction_path_str = self.extraction_path_entry.get().strip()
        if not extraction_path_str:
            messagebox(
                title="Missing Extraction Path",
                message="You must specify an extraction path before splitting.",
                icon="warning",
                option_1="Ok"
            )
            return

        extraction_path = Path(extraction_path_str)

        self.controller.configure(cursor="watch")
        self.controller.update()

        try:
            spliter = SubmoduleSpliter(
                self.controller.workspace_path,
                self.controller.csv_path,
                self.controller.project_name,
                self.controller.project_path,
                self.controller.groovies_path,
                self.controller.library_name,
                domain_csv_path=Path(self.domain_csv_path),
                to_split_screen=True,
            )
            spliter.split_all(
                self.subs_project,
                set(),
                extraction_path,
            )
            messagebox(
                title="Process Completed",
                message="Submodule split finished.",
                icon="info",
                option_1="Ok"
            )
        except Exception as exception:
            messagebox(
                title="An error has occurred",
                message="Please check the log for more information.",
                icon="warning",
                option_1="Ok"
            )
            raise exception
        finally:
            self.controller.configure(cursor="")
