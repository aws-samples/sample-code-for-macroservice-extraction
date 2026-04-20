
import json
import sys
from collections import defaultdict

def extract_cobol_calls(json_file_path, output_file_path):
    """
    Extract COBOL-to-COBOL program calls from JSON and write to text file.
    
    Format:
    CALLINGPROGRAM;
    ;CALLEDPROGRAM1
    ;CALLEDPROGRAM2
    """
    
    # Read the JSON file
    with open(json_file_path, 'r') as f:
        data = json.load(f)
    
    # Dictionary to store calling program -> list of called programs
    cobol_calls = defaultdict(list)
    
    # Process each item in the JSON
    for item in data:
        # Check if this is a COBOL program (type 'COB')
        if item.get('type') == 'COB':
            calling_program = item.get('name')
            dependencies = item.get('dependencies', [])
            
            # Look through dependencies for COBOL program calls
            for dep in dependencies:
                # Check if dependency is another COBOL program
                if dep.get('type') == 'COB':
                    called_program = dep.get('name')
                    cobol_calls[calling_program].append(called_program)
    
    # Write to output file
    with open(output_file_path, 'w') as f:
        # Sort calling programs alphabetically for consistency
        for calling_program in sorted(cobol_calls.keys()):
            # Write calling program
            f.write(f"{calling_program};")
            f.write("\n")
            
            # Write all called programs (sorted for consistency)
            for called_program in sorted(cobol_calls[calling_program]):
                f.write(f";{called_program}")
                f.write("\n")

# Command-line usage
if __name__ == "__main__":
    if len(sys.argv) != 3:
        print("Usage: python jsonConverter.py <input_json_file> <output_txt_file>")
        print("Example: python jsonConverter.py dependencies.json cobol_dependencies.csv")
        sys.exit(1)
    
    input_file = sys.argv[1]
    output_file = sys.argv[2]
    
    try:
        extract_cobol_calls(input_file, output_file)
        print(f"Successfully extracted COBOL dependencies from '{input_file}' to '{output_file}'")
    except FileNotFoundError:
        print(f"Error: Input file '{input_file}' not found")
        sys.exit(1)
    except json.JSONDecodeError:
        print(f"Error: '{input_file}' is not a valid JSON file")
        sys.exit(1)
    except Exception as e:
        print(f"Error: {e}")
        sys.exit(1)

