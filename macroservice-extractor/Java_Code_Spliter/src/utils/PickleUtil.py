
from dataclasses import fields


def validate_pickle(pickle_data, dataclass_type):
    
    # Get fields from current dataclass
    current_fields = {field.name for field in fields(dataclass_type)}
    
    # Get fields from pickled data
    pickle_fields = set(vars(pickle_data).keys())
    
    # Compare fields
    if current_fields != pickle_fields:
        return False
        
    return True