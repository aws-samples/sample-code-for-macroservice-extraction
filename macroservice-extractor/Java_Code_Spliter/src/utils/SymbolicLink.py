from pathlib import Path

def copy_with_symlinks(source: Path, destination: Path):
    """
    Create a symbolic only on the file, folder a recreate.
    The reason why it's needed, is when working with app that use "cd ..", like javascript,
    it will go back from the real folder that the link do reference to, not where the symbolic folder is.
    """
    if source.is_dir():
        destination.mkdir(parents=True, exist_ok=True)
        for file_folder in source.iterdir():
            if file_folder.is_dir():
                new_destination = destination / file_folder.name
                new_destination.mkdir(parents=True)
                copy_with_symlinks(file_folder, new_destination)
            else:
                (destination / file_folder.name).symlink_to(file_folder)
    else :
        (destination).symlink_to(source)
