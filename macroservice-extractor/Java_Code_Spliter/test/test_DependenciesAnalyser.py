from pathlib import Path
from DependenciesAnalyser import DependenciesAnalyser
import pytest

from dataClass.DependenciesAnalysis import DependenciesAnalysis
from utils.Enums import SubProjects
from utils.Errors import ModulePathException


class TestDependenciesAnalyser:
    @pytest.fixture
    def analyser(self):
        dependencies_analyser = DependenciesAnalyser(Path("Java_Code_Spliter\\test\\ressources\\") ,'com/mon/supertest', 'test', Path('not_needed'), Path("Java_Code_Spliter\\test\\ressources\\signature-dependencies.csv"), [SubProjects.ENTITIES.value, SubProjects.SERVICE.value] )
        dependencies_analyser.auto_save = False
        dependencies_analyser.cross_dependencies_save = False
        dependencies_analyser.update_full()
        return dependencies_analyser

    def test_read_java_folder_to_analyse_import(self, analyser : DependenciesAnalyser ):
        dependencies_analysis : DependenciesAnalysis  = analyser._DependenciesAnalyser__read_java_folder_to_analyse_import(Path("Java_Code_Spliter\\test\\ressources\\test___read_java_folder_to_analyse_import"), SubProjects.ENTITIES.value )
        assert list(dependencies_analysis.import_dependencies_dict.keys()) == ['test']
        assert list(dependencies_analysis.import_dependencies_dict['test']).sort() == ['common.business.report.support.ta0060p2p2tot01', 'ta0060.business.sndoprmsg.msgquelist', 'ta0060.business.model.ta0060constant', 'ta0060.business.sndoprmsg.msgqueuenbr', 'ta0060.service.dataholdermapper', 'ta0060.business.sndoprmsg.qualmsgfile', 'common.business.report.support.ta0060p1p1eor', 'ta0060.business.sndoprmsg.rwait', 'common.business.report.support.ta0060p1p1det01', 'common.business.report.support.ta0060p1p1noact', 'common.business.file.support.dao.fileids', 'ta0060.business.sndoprmsg.message', 'ta0060.business.sndoprmsg.rrecvlen', 'common.business.report.support.ta0060p2p2hdg', 'common.business.report.support.ta0060p2p2noact', 'ta0060.business.sndoprmsg.apierror', 'common.business.report.support.ta0060p1p1hdg', 'ta0060.business.sndoprmsg.msgdtalen', 'common.business.report.support.ta0060p2p2det01', 'common.business.report.support.ta0060p2p2eor', 'common.business.report.support.ta0060p1p1tot01', 'cq0400.business.context.cq0400context', 'ta0060.business.context.ta0060context', 'ta0060.business.sndoprmsg.rcvm0100', 'ta0060.service.ta0060process', 'ta0060.business.sndoprmsg.rstackcnt'].sort()
        assert dependencies_analysis.bluage_dependencies_dict == {}

    def test_read_dependecies_csv(self,analyser):
        test_values = analyser._DependenciesAnalyser__read_dependecies_csv()
        good_result = {'test_1': {'test_1_2', 'test_1_3', 'test_1_6', 'test_1_4', 'test_1_7', 'test_1_1', 'test_1_5'}, 'test_2': {'test_2_1', 'test_2_2'}, 'test_3': set()}
        assert len(test_values) == 3
        assert good_result["test_1"] == test_values["test_1"]
        assert good_result["test_2"] == test_values["test_2"]
        assert good_result["test_3"] == test_values["test_3"]
        
    def test_wrong_module(self):
        dependencies_analyser = DependenciesAnalyser(Path("Java_Code_Spliter\\test\\ressources\\") ,'com/mon/supertest', 'test', Path('not_needed'), Path("Java_Code_Spliter\\test\\ressources\\signature-dependencies.csv"), ["No Good"] )
        dependencies_analyser.auto_save = False
        dependencies_analyser.cross_dependencies_save = False
        try: 
            dependencies_analyser.update_full()
        except ModulePathException : 
            return

        assert(False)

    def test_get_dependencies(self, analyser : DependenciesAnalyser ):
        result = analyser.retreive_dependencies(set(["test_1"]),[])
        entites = [ 'test_1.business.context.entities_test_11',
                    'test_1.business.model.entities_test_12',
                    'test_1.business.context.entities_test_13',
                    'test_2.business.context.entities_test_24',
                    'test_2.business.model.entities_test_25',
                    'test_2.business.model.entities_test_26' ]
        assert (sorted(entites) == sorted(result.program_dependencies["entities"]))

        

        
