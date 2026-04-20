from pathlib import Path

from utils.Errors import FileOrFolderNotFoundException


def analyze_groovy(groovie : Path, dao_dict : dict[str, set[str]]) -> set[str]:
    dependencies = set()
    with open(groovie, "r") as open_file:
        for line in open_file:
            if "withParam(" in line : 
                line_parts = line.split('"')
                number_of_param = ( len(line_parts) - 1 ) // 2 # logic is there always something at the left of a pair of " [--> /2] and something a the beggining [--> -1]
                for param in range(0, number_of_param ):
                    dependencie = line_parts[1 + param *2]
                    if dependencie not in  dao_dict : 
                        # in case we need the id to be uppercase 
                        dependencie = dependencie.upper()
                
                    if dependencie in  dao_dict : 
                        dao_programs = dao_dict[dependencie]
                        dependencies.update(dao_programs)

            if "class" in line and "extends" in line :
                dependencie : str = line.split("class")[1].split("extends")[0]
                dependencie = dependencie.strip()
                if dependencie not in  dao_dict : 
                    # in case we need the id to be uppercase 
                    dependencie = dependencie.upper()
                
                if dependencie in  dao_dict : 
                    dao_programs = dao_dict[dependencie]
                    dependencies.update(dao_programs)
                    
    return dependencies


def analyze_groovies_folder(groovies_folder_path : Path, dao_dict : dict[str, set[str]], groovies_dependencies_dict : dict[str,set[str]]  = dict() , groovies_names : dict[str, str] = dict()) -> tuple[dict[str,set[str]], dict[str, str]] :
    if not groovies_folder_path.exists():
        raise FileOrFolderNotFoundException(groovies_folder_path.name)

    for file in groovies_folder_path.iterdir() :
        if file.is_file():
            # cannot take use the stem method, as we sometime have double extention and it only remove one. 
            groovy_id = file.name.split(".")[0].upper()
            groovies_names[groovy_id] = file.name
            groovies_dependencies_dict[groovy_id] = analyze_groovy(file, dao_dict)
        else : 
            analyze_groovies_folder(file, dao_dict, groovies_dependencies_dict, groovies_names )

    return groovies_dependencies_dict, groovies_names