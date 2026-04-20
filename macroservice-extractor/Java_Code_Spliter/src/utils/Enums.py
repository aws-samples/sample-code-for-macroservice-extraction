from enum import Enum

class Pages(Enum):
    ProjectSettingPage = "ProjectSettingPage"
    AdvancedPage = "AdvancedPage"
    CommonPage = "CommonPage"
    MavenSplitPage = "MavenSplitPage"
    LoadWorkSpacePage = "LoadWorkSpacePage"
    CopySplitPage = "CopySplitPage"
    SubmoduleSplitPage = "SubmoduleSplitPage"

class SubProjects(Enum):
    ENTITIES = 'entities'
    SERVICE = 'service'


class ForRegex(Enum):
    registerDAOList = ['DAOManager.registerOldDAO', 'DAOManager.registerDAO' ] # product change it
    