import csv
from pathlib import Path

def save_dict_in_dict_to_csv(dictionary_to_save : dict[str, dict[str, set[str]]], file_name : str, folder : Path):
    if not folder.exists():
        folder.mkdir(parents=True, exist_ok=True)

    file_path : Path = folder /  file_name
    with open(file_path, 'w', newline='') as open_file:
        writer = csv.writer(open_file , quoting=csv.QUOTE_MINIMAL )
        for key1, underdict in dictionary_to_save.items():
            for key2, list_values in underdict.items():
                values_list = list(list_values)
                writer.writerow([key1 +" with " +  key2 + ": " + values_list[0]] + values_list[1:])


def save_dict_to_csv(dictionary_to_save : dict, file_name : str, folder : Path):
    if not folder.exists():
        folder.mkdir(parents=True, exist_ok=True)

    file_path : Path = folder /  file_name
    with open(file_path, 'w', newline='') as open_file:
        writer = csv.writer(open_file)
        for key, values in dictionary_to_save.items():
            writer.writerow([key] + list(values))