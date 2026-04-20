
from pathlib import Path
import pickle
import customtkinter as tk


from Spliter.SymbolicCopySpliter import SymbolicCopySpliter
from utils.PickleUtil import validate_pickle
from dataClass.ExecutionData import ExecutionData
from Spliter.MavenSpliter import MavenSpliter
from utils.Enums import Pages
from utils.Errors import InvalidConfigurationException

class Controller(tk.CTk):
    maven_spliter : MavenSpliter
    symbolic_copy_spliter : SymbolicCopySpliter
    # from ProjectSettingPage
    project_name : str  = ""
    project_path : Path = Path()
    common_set : set[str] = set()
    # from loadWorkSpacePAge
    workspace_path : Path = Path()
    csv_path : Path = Path()
    # from AdvancedPage
    library_name : str  = "com/"
    groovies_path : Path = Path()
    project_folder_entry : str
    project_config_folder : Path = Path("/mvn_split_config")
    project_config_file : Path = project_config_folder / 'lastRun.pkl'
    # should be its on windows to update on each project.
    ingored_program : list[str] =  ["program", "scheduler", "restapi", "common", "message", "servlet", "clcmd","filters" ]
    pages_dict : dict[Pages, tk.CTkFrame] = dict()
    execution_data : ExecutionData = ExecutionData()
    


    def __init__(self):
        super().__init__()
        self.load_last_run()
        tk.set_appearance_mode("dark")
        # Container for all frames
        main_frame = tk.CTkFrame(self)
        main_frame.pack(side="top", fill="both", expand=True)
        self.title("Maven Split")
        
        self.pack_propagate(True)
        self.grid_propagate(True)

        # import create here to solve issue iwth circular dependency cause by the typing. 
        from screens.CommonPage import CommonPage
        from screens.MavenSplitPage import MavenSplitPage
        from screens.ProjectSettingPage import ProjectSettingPage
        from screens.AdvancedPage import AdvancedPage
        from screens.LoadWorkSpacePage import LoadWorkSpacePage
        from screens.CopySplitPage import CopySplitPage
        from screens.SubmoduleSplitPage import SubmoduleSplitPage

        
        for descriptor, frame_type in [(Pages.LoadWorkSpacePage,LoadWorkSpacePage), (Pages.ProjectSettingPage, ProjectSettingPage), (Pages.MavenSplitPage , MavenSplitPage), (Pages.CopySplitPage , CopySplitPage),(Pages.CommonPage , CommonPage), (Pages.AdvancedPage, AdvancedPage), (Pages.SubmoduleSplitPage, SubmoduleSplitPage)]:
            frame = frame_type(main_frame, self)
            frame.grid(row=0, column=0, sticky="nsew")
            self.pages_dict[descriptor] = frame


        self.show_frame(Pages.LoadWorkSpacePage)

    def show_frame(self, page : Pages):
        if page not in self.pages_dict :
            raise ValueError(f"Page {page} not found")
        frame = self.pages_dict[page]
        # Call update method if it exists
        if hasattr(frame, "update_screen"):
            frame.update_screen(self)  # type: ignore
        frame.tkraise()

    def convert_to_list(self, frame, list_entry : tk.CTkTextbox ):
        """Convert the text content to a list"""
        try:
            programs = [[program.strip()] for program in list_entry.get("1.0", tk.END).split('\n') if program.strip()]
            return programs
        except Exception as e:
            print(f"Error parsing text entry: {str(e)}")
            return []
        


    def save_last_run(self):
        if not self.project_config_folder.exists(): 
            self.project_config_folder.mkdir()


        self.execution_data.project_name = self.project_name 
        self.execution_data.project_folder = str(self.project_path)
        self.execution_data.library_name = self.library_name
        self.execution_data.workspace_path = str(self.workspace_path)
        self.execution_data.csv_path = str(self.csv_path)
        self.execution_data.groovies_path = str(self.groovies_path)


        # Save pickle
        with self.project_config_file.open('wb') as open_file:
            pickle.dump(self.execution_data, open_file)

    def load_last_run(self):

        if not self.project_config_file.exists(): 
            return
        
        with open(self.project_config_file, "rb") as open_file:
            try:
                executionData : ExecutionData = pickle.load(open_file)
            except Exception as exception:
                print("Error when loading last run.")
                print(exception)
                return
            
            is_valid = validate_pickle(executionData,ExecutionData)
            if is_valid:
                self.execution_data = executionData
                # Extract Setting Paramters
                self.project_name = self.execution_data.project_name
                self.project_path = Path(self.execution_data.project_folder) if self.execution_data.project_folder else Path()
                self.library_name = self.execution_data.library_name
                self.workspace_path = Path(self.execution_data.workspace_path) if self.execution_data.workspace_path else Path()
                self.csv_path = Path(self.execution_data.csv_path) if self.execution_data.csv_path else Path()
                self.groovies_path = Path(getattr(self.execution_data, 'groovies_path', '')) if getattr(self.execution_data, 'groovies_path', '') else Path()

    def update_spliter(self):
        if hasattr(self, 'workspace_path') and hasattr(self, 'csv_path'):
            if self.project_path and self.groovies_path:
                self.maven_spliter = MavenSpliter(
                    self.workspace_path, 
                    self.csv_path,
                    self.project_name,
                    self.project_path,
                    self.groovies_path,
                    self.library_name
                )