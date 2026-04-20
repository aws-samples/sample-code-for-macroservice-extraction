
# Java Code Splitter

A Python-based tool designed to analyze and split large Java codebases into smaller, manageable modules by minimizing program dependencies. The tool takes a CSV list of programs as input and creates optimized splits of the codebase.

## Overview

This project was originally developed manually and is now being documented with AI assistance. The tool helps break down monolithic Java applications into smaller, more maintainable pieces while preserving functionality and minimizing cross-dependencies.

## Key Features

- **Dependency Analysis**: Analyzes Java import statements and dependencies
- **Program Identification**: Extracts program identifiers from Java codebase
- **Multiple Split Strategies**: Supports different splitting approaches (Maven, Symbolic Copy, Full Copy)
- **DAO Management**: Handles Data Access Object dependencies
- **Web Component Support**: Optional web module splitting
- **Groovy Support**: Analyzes Groovy dependencies
- **Configuration-Driven**: YAML-based configuration system

## Architecture

### Core Components

#### Data Classes (`src/dataClass/`)
- **Program.py**: Represents individual programs with identifiers
- **Split.py**: Contains split configuration and dependencies
- **ProjectConfig.py**: Project-wide configuration settings
- **SplitConfig.py**: Split-specific configuration
- **DependenciesAnalysis.py**: Dependency analysis results
- **ExecutionData.py**: Runtime execution information

#### Splitters (`src/Spliter/`)
- **Spliter.py**: Abstract base class for all splitters
- **MavenSpliter.py**: Maven-based project splitting
- **SymbolicCopySpliter.py**: Creates symbolic links for split projects
- **FullCopySpliter.py**: Creates complete copies of split projects
- **SubmoduleSpliter.py**: Creates complete copies of project with independent submodules

#### Analysis Tools
- **DependenciesAnalyser.py**: Main dependency analysis engine
- **ProgramId.py**: Program identification and mapping
- **GrooviesAnalyser.py**: Groovy file analysis

#### User Interface (`src/screens/`)
- **MainScreen.py**: Main GUI interface
- **LoadWorkSpacePage.py**: Workspace loading interface
- **MavenSplitPage.py**: Maven split configuration
- **CopySplitPage.py**: Copy split configuration
- **ProjectSettingPage.py**: Project settings management

## Data Preparation

### Converting AWS Transform JSON to CSV

If you're working with **AWS Transform** output instead of Bluinsights, you'll need to convert the JSON dependency file to CSV format before using the splitter tool. The JsonConverter.py utility standardizes AWS Transform JSON output into the CSV format expected by the Java Code Splitter.

#### Usage

```bash
py jsonConverter.py INPUTFILE.json OUTPUTFILE.csv
```

#### Parameters
- **INPUTFILE.json**: Path to the AWS Transform JSON output file containing dependency information
- **OUTPUTFILE.csv**: Path where the converted CSV file will be saved

#### Example

```bash
py jsonConverter.py aws-transform-dependencies.json dependencies.csv
```

#### When to Use
- **AWS Transform projects**: Use this converter when your dependency data comes from AWS Transform
- **Bluinsights projects**: CSV files from Bluinsights can be used directly without conversion

The converted CSV file can then be used with the `split_csv_path` parameter in your command configuration YAML file.

## Configuration

The Java Code Splitter requires **two separate YAML configuration files** to operate:

### 1. Command Configuration YAML (`command.yml`)

This file contains the **execution parameters** that control how the splitter runs. It specifies what action to perform and where to find the necessary files.

#### Required Settings

```yaml
action_type: split_copy
project_config_path: /path/to/project_config.yml
extraction_path: /path/to/output/splits/
split_csv_path: /path/to/programs.csv
to_split_web: false
to_delete: true
to_load_dependencies: false
```

#### Parameters Explained

- **action_type**: The operation to perform
  - `split`: Split the codebase using Maven approach
  - `split_copy`: Create symbolic link copies of split modules
  - `full_split_copy`: Create full copies of split modules
  - `analyse`: Analyze the Java project for dependencies
  - `unsplit`: Reverse a previous split operation
  - `update_split`: Update an existing split with new programs

- **project_config_path**: Path to the project configuration YAML file (see below)

- **extraction_path**: Directory where the split projects will be created

- **split_csv_path**: Path to CSV file containing the list of programs to split

- **to_split_web**: Boolean flag to include web components in the split
  - `true`: Include web module
  - `false`: Exclude web module

- **to_delete**: Boolean flag to delete existing output folder before splitting
  - `true`: Delete and recreate output directory
  - `false`: Keep existing files (may cause conflicts)

- **to_load_dependencies**: Boolean flag to load additional dependencies from Bluage CSV
  - `true`: Load additional dependency information
  - `false`: Use only standard dependency analysis

#### Example Command Configuration

```yaml
action_type: split_copy
project_config_path: C:/Users/Administrator/Start/codecommit-codesplit/codecommit-codesplit/ressources/project_config.yml
extraction_path: C:/Users/Administrator/newCard/splits/
split_csv_path: C:/Users/Administrator/Start/codecommit-codesplit/codecommit-codesplit/Signature_WorkSpace/CSV/cc00.csv
to_split_web: false
to_delete: true
to_load_dependencies: false
```

### 2. Project Configuration YAML (`project_config.yml`)

This file contains **project-specific settings** that describe your Java codebase structure and dependencies.

#### Required Settings

```yaml
workspace_path: /path/to/workspace
dependencies_bluage_path: /path/to/dependencies.csv
project_name: app
project_path: /path/to/java/project
project_library_name: com/company/app
groovy_path: /path/to/groovy/scripts
sub_project_list:
  - entities
  - service
runtime_included:
  - service:
    - program/utils/**.*
    - servlet/**.*
```

#### Parameters Explained

- **workspace_path**: Root directory of your workspace containing project files

- **dependencies_bluage_path**: Path to the CSV file containing dependency information
  - For Bluinsights: Use the original CSV file
  - For AWS Transform: Use the CSV file generated by JsonConverter.py

- **project_name**: Name of your Java project (typically the root module name)

- **project_path**: Full path to your Java project codebase directory

- **project_library_name**: Java package structure using forward slashes
  - Example: `com/company/app` for package `com.company.app`

- **groovy_path**: Path to Groovy script files (if your project uses Groovy)
  - Leave empty or omit if not using Groovy

- **sub_project_list**: List of subprojects/modules in your codebase
  - Common examples: `entities`, `service`, `web`, `common`, `utils`

- **runtime_included**: Runtime dependencies for each subproject
  - Specifies which files/packages should be included at runtime for each module
  - Uses glob patterns (e.g., `**.*` for all files in subdirectories)

- **dao_ids_included** (optional): List of Data Access Object identifiers to include
  - Example: `["DAO1", "DAO2", "CustomerDAO"]`

#### Example Project Configuration

```yaml
workspace_path: C:/Users/Administrator/Start/codecommit-codesplit/codecommit-codesplit/Signature_WorkSpace
dependencies_bluage_path: C:/Users/Administrator/Start/codecommit-codesplit/codecommit-codesplit/ressources/card-demo-dependencies.csv
project_name: app
project_path: C:/Users/Administrator/newCard/codetransform/generated/codebase
project_library_name: com/company/app
groovy_path: C:/Users/Administrator/eclipse-workspace/Servers/working/scripts
sub_project_list:
  - entities
  - service
runtime_included:
  - service:
    - program/utils/**.*
    - servlet/**.*
```

### 3. Programs CSV File

A simple CSV file listing the programs you want to split, one program name per line:

```
program1
program2
program3
```
You can create this file within Workspace/CSV folder to define the split that is needed. Additionally, within Workspace, you can define common programs in a csv file
with the same format to reduce the amount of programs listed in each split csv file.

#### If using submodule option
```
submoduleName1
program1
program2
program3

submoduleName2
program4
program5
program6
```

### How the Configuration Files Work Together

1. You create both YAML files with your project settings
2. The **command.yml** references the **project_config.yml** via the `project_config_path` parameter
3. When you run the splitter, you pass the command.yml file
4. The tool loads the project configuration from project_config.yml
5. The splitter executes the specified action using both configurations

## Usage

### Command Line Interface

The tool can be used via command line with various options:

```bash
python MainCommandLine.py -t <action_type> -c <config_file> --csv <programs_csv>
```

#### Using Configuration Files (Recommended)

The recommended approach is to use the command configuration YAML file:

```bash
python MainCommandLine.py -c command.yml
```

This method reads all parameters from the command.yml file, which in turn references the project_config.yml file.

#### Using Command Line Parameters

Alternatively, you can specify parameters directly on the command line:

```bash
python MainCommandLine.py -t split_copy -c project_config.yml --csv programs.csv -e /output/path
```

#### Available Actions
- `split`: Split the codebase using Maven approach
- `split_copy`: Create symbolic link copies of split modules
- `full_split_copy`: Create full copies of split modules
- `analyse`: Analyze the Java project for dependencies
- `unsplit`: Reverse a previous split operation
- `update_split`: Update an existing split with new programs
- 'submodule_split': Split codebase into domains

#### Key Parameters
- `-t, --type`: Action type (split, analyse, etc.)
- `-c, --config`: Path to configuration YAML file
- `--csv`: Path to CSV file containing programs to split
- `-e, --extraction_path`: Output path for split projects
- `-d, --delete`: Delete existing output folder if present
- `--daos`: Path to CSV file containing DAO dependencies
- `--web`: Include web components in split
- `--debug`: Enable debug logging
- `-l, --load_dependencies`: Load additional dependencies from Bluage CSV

### Quick Start Guide

1. **Prepare your input files:**
   - Create `project_config.yml` with your Java project settings
   - Create `command.yml` with execution parameters
   - Create a CSV file listing programs to split
   - (Optional) Convert AWS Transform JSON to CSV using JsonConverter.py

2. **Run the splitter:**
   ```bash
   python MainCommandLine.py -c command.yml
   ```

3. **Check the output:**
   - Split projects will be created in the `extraction_path` directory
   - Review logs for any warnings or errors
   - Verify that dependencies are correctly resolved

## Dependencies

### Required Python Packages
- `pathlib`: File path handling
- `pickle`: Data serialization
- `yaml`: Configuration file parsing
- `csv`: CSV file processing
- `argparse`: Command line argument parsing
- `dataclasses`: Data structure definitions

### Java Project Requirements
- Maven-based Java project structure
- Standard Java package organization
- DAO registration files
- Bluage dependency analysis files (optional)

## Project Structure

```
src/
├── controller/          # Application controllers
├── dataClass/          # Data models and configurations
├── screens/            # GUI components
├── Spliter/           # Core splitting logic
├── utils/             # Utility functions and helpers
├── Build.py           # Build automation
├── DependenciesAnalyser.py  # Main analysis engine
├── GrooviesAnalyser.py     # Groovy analysis
├── MainCommandLine.py      # CLI entry point
├── MainScreen.py          # GUI entry point
└── ProgramId.py          # Program identification
```

## Key Algorithms

### Dependency Analysis
1. **Import Analysis**: Scans Java files for import statements
2. **DAO Extraction**: Identifies Data Access Object dependencies
3. **Cross-Reference Resolution**: Resolves dependencies between modules
4. **Circular Dependency Detection**: Identifies and handles circular references

### Splitting Strategy
1. **Program Grouping**: Groups related programs together
2. **Dependency Minimization**: Reduces cross-module dependencies
3. **Module Creation**: Creates separate modules with minimal coupling
4. **Configuration Generation**: Generates Maven/build configurations

## Error Handling

The tool includes comprehensive error handling for:
- Missing configuration files
- Invalid CSV formats
- Circular dependencies
- File access issues
- Module path problems

## Logging

Configurable logging system with:
- Debug mode for detailed analysis
- Warning messages for potential issues
- Error reporting with context
- Progress tracking for long operations

## Future Enhancements

- Support for additional build systems (Gradle, Ant)
- Enhanced GUI with visual dependency graphs
- Integration with IDE plugins
- Automated testing of split results
- Performance optimization for large codebases

## Contributing

This project is currently being documented and enhanced. The original implementation was done manually and is being improved with AI assistance to add proper documentation and maintainability features.
