import os
import platform
import subprocess
import shutil
from pathlib import Path
from utils.Logger import get_logger

logger = get_logger("Builder")

def change_directory(path):
    """Change to the specified directory"""
    try:
        os.chdir(path)
        print(f"Changed directory to: {os.getcwd()}")
    except FileNotFoundError:
        print(f"Error: Directory '{path}' not found.")
        exit(1)


def clean_build_files():
    """Clean all build artifacts except final executables"""
    dirs_to_remove = ['build', '__pycache__']
    # Remove spec files
    for spec_file in Path('.').glob('*.spec'):
        os.remove(spec_file)
    # Remove build directories
    for dir_name in dirs_to_remove:
        if os.path.exists(dir_name):
            shutil.rmtree(dir_name)

def build_executables():
    # Create dist directory if it doesn't exist
    os.makedirs('dist', exist_ok=True)
    
    # Common PyInstaller options
    common_options = [
        '--onefile',        # Create a single file
        '--clean',          # Clean PyInstaller cache
        '--noconfirm',      # Replace existing files
        #'--strip'           # Remove debugging symbols
    ]
    
    try:
        # Build MainCommandLine for current platform
        if platform.system() == 'Windows':
            # Windows builds
            subprocess.run([
                'pyinstaller',
                *common_options,
                '--name', 'MainCommandLine_windows',
                'src/MainCommandLine.py'
            ], check=True)
            #DEFUNT SCREENS
            #subprocess.run([
            #    'pyinstaller',
            #    *common_options,
            #    '--name', 'MainScreen_windows',
            #    'src/MainScreen.py'
            #], check=True)
            
        elif platform.system() == 'Linux':
            # Linux build (MainCommandLine only)
            subprocess.run([
                'pyinstaller',
                *common_options,
                '--name', 'MainCommandLine_linux',
                'src/MainCommandLine.py'
            ], check=True)

    finally:
        # Clean up build files
        logger.info("Cleaning ...")
        clean_build_files()

    logger.info("Build completed! Check the 'dist' directory for executables.")

if __name__ == "__main__":
    change_directory('C:/Users/sbouccha/spliter/Java_Code_Spliter')
    build_executables()
