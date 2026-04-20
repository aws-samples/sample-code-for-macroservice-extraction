

from pathlib import Path
from utils.csvUtility import save_dict_in_dict_to_csv, save_dict_to_csv


def test_save_dict_to_csv_with_list():
    dict_to_test = dict()
    dict_to_test["test1"] =  ["a", "bb", "ccc"]
    dict_to_test["test2"] = ["1", "22", "333"]
    dict_to_test["test3"] =  [ 4444, 55555, 666666]
    dict_to_test["test4"] =  ["1", "bb",  666666]
    path_to_save =  Path("Java_Code_Spliter/test/results/")

    save_dict_to_csv(dict_to_test , "test_save_csv_list", path_to_save)
    dict_to_test_path : Path = path_to_save / "test_save_csv_list"
    assert(__compare_file_with_string(dict_to_test_path, 
"""test1,a,bb,ccc
test2,1,22,333
test3,4444,55555,666666
test4,1,bb,666666""" ))


def test_save_dict_to_csv_with_set():
    dict_to_test = dict()
    dict_to_test["test1"] = set(["a", "bb", "ccc"])
    dict_to_test["test2"] = set(["1", "22", "333"])
    dict_to_test["test3"] = set([ 4444, 55555, 666666])
    dict_to_test["test4"] = set(["1", "bb",  666666])
    path_to_save =  Path("Java_Code_Spliter/test/results/")

    save_dict_to_csv(dict_to_test , "test_save_csv_set", path_to_save)
    dict_to_test_path : Path = path_to_save / "test_save_csv_set"
    # assert is more complex because set change order 
    assert(__compare_file_with_string(dict_to_test_path, 
f"""test1,{','.join(dict_to_test["test1"])}
test2,{','.join(dict_to_test["test2"])}
test3,{','.join(str(x) for x in dict_to_test["test3"])}
test4,{','.join(str(x) for x in  dict_to_test["test4"])}""" ))




def test_save_dict_in_dict_to_csv_with_list():
    dict_to_test : dict[str : dict[str, list[str]]] = dict()
    dict_to_test["test1"] = dict()
    dict_to_test["test1"]["under_test1"] = ["a->bb->ccc"]
    dict_to_test["test1"]["under_test2"] = ["1->22->333"]

    path_to_save =  Path("Java_Code_Spliter/test/results/")

    save_dict_in_dict_to_csv(dict_to_test , "test_save_csv_dict_in_dict", path_to_save)
    dict_to_test_path : Path = path_to_save / "test_save_csv_dict_in_dict"
    assert(__compare_file_with_string(dict_to_test_path, 
"""test1 with under_test1: a->bb->ccc
test1 with under_test2: 1->22->333""" ))




def __compare_file_with_string(file_path : Path , string : str):
    with open(file_path, 'r') as open_file:
        file_lines = open_file.readlines()
        string_lines = string.split('\n')
        return [line.strip() for line in file_lines] == [line.strip() for line in string_lines]
    
