

import MainCommandLine
from utils.Errors import MissingEntrypointInputException


def test_MainCommandLine( monkeypatch ):
    # Simulate command line arguments
    test_args = ['mainApp.py']
    monkeypatch.setattr('sys.argv', test_args)
    
    # Run the main function
    try:
        MainCommandLine.main()
    except MissingEntrypointInputException :
        return

    assert(False)
