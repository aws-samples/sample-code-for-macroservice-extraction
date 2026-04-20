# Technical Overview - Java Code Splitter

## Project Purpose

This tool addresses the challenge of breaking down large, monolithic Java codebases into smaller, more manageable modules. It analyzes dependencies, identifies program relationships, and creates optimized splits that minimize cross-module coupling.

## Core Problem Solved

**Input**: Large Java codebase + CSV list of programs to extract
**Output**: Smaller, focused modules with minimal dependencies

## Technical Architecture

### 1. Analysis Phase
- **Java Import Scanning**: Parses all `.java` files to extract import statements
- **DAO Dependency Mapping**: Identifies Data Access Object relationships via `FileIds` references
- **Program Identification**: Maps Java classes to logical program groups
- **Groovy Integration**: Analyzes Groovy scripts for additional dependencies

### 2. Dependency Resolution
- **Transitive Dependencies**: Follows dependency chains to find all required components
- **Circular Detection**: Identifies and handles circular dependency patterns
- **Cross-Module Analysis**: Minimizes dependencies between split modules
- **Runtime Dependencies**: Includes necessary runtime components

### 3. Splitting Strategies

#### Maven Splitter (`MavenSpliter.py`)
- Modifies existing Maven project structure
- Updates `pom.xml` files for new modules
- Maintains build system integrity
- Supports incremental updates

#### Symbolic Copy Splitter (`SymbolicCopySpliter.py`)
- Creates symbolic links to original files
- Minimal disk space usage
- Maintains connection to source
- Ideal for development environments

#### Full Copy Splitter (`FullCopySpliter.py`)
- Creates complete independent copies
- Full isolation between modules
- Suitable for production deployment
- Higher disk space requirements

### 4. Configuration System

#### Project Configuration
```python
@dataclass
class ProjectConfig:
    workspace_path: Path           # Root workspace directory
    dependencies_bluage_path: Path # External dependency analysis
    project_name: str             # Base project name
    project_path: Path            # Main project location
    project_library_name: str     # Java package prefix
    sub_project_list: list[str]   # Module types (entities, service, etc.)
    runtime_included: dict        # Runtime dependency mappings
    groovies_path: Path          # Groovy scripts location
    dao_ids_included: list[str]   # Required DAO identifiers
```

#### Split Configuration
```python
@dataclass
class Split:
    main_groups: set[str]                    # Primary program groups
    program_dependencies: dict[str,set[str]] # Module-to-program mappings
    basic_program: set[str]                  # Core programs
    web_dependencies: set[str]               # Web component dependencies
    DAOs: set[str]                          # Required Data Access Objects
```

## Key Algorithms

### Dependency Analysis Algorithm
```python
def find_dependencies(programs: set[str], daos: set[str], skip_dependencies: bool) -> Split:
    1. Load existing analysis or perform full scan
    2. For each program in input list:
       a. Find direct imports from Java files
       b. Resolve DAO dependencies via FileIds
       c. Follow transitive dependencies
       d. Check for circular references
    3. Group programs by module type
    4. Minimize cross-module dependencies
    5. Return optimized Split configuration
```

### Program Identification Process
```python
def analyze_java_folder(folder_path: Path) -> dict:
    1. Recursively scan directory structure
    2. For each .java file:
       a. Extract package name from file path
       b. Map to logical program group
       c. Store class-to-module relationships
    3. Build comprehensive program registry
    4. Cache results for future use
```

## Data Flow

```
CSV Input → Program List → Dependency Analysis → Split Generation → Module Creation
    ↓              ↓              ↓                 ↓              ↓
Programs.csv → Set[str] → DependenciesAnalyser → Split → Splitter Implementation
```

## File Processing Pipeline

### 1. Java File Analysis
- **Import Extraction**: Regex-based parsing of import statements
- **Class Relationship Mapping**: Identifies extends/implements relationships
- **DAO Reference Detection**: Finds `FileIds.` references for data access
- **Screen Component Analysis**: Special handling for UI components

### 2. Dependency Resolution
- **Direct Dependencies**: From import statements
- **Transitive Dependencies**: Following dependency chains
- **Runtime Dependencies**: From configuration mappings
- **External Dependencies**: From Bluage analysis files

### 3. Module Generation
- **File Organization**: Groups related classes into modules
- **Build Configuration**: Generates Maven pom.xml files
- **Dependency Management**: Updates module dependencies
- **Web Component Handling**: Optional web module creation

## Performance Considerations

### Caching Strategy
- **Pickle Serialization**: Caches analysis results to avoid re-processing
- **Incremental Updates**: Only re-analyzes changed components
- **Timeout Handling**: Prevents hanging on locked files

### Memory Management
- **Streaming Processing**: Processes large codebases incrementally
- **Selective Loading**: Only loads required analysis data
- **Garbage Collection**: Cleans up temporary data structures

## Error Handling Patterns

### File System Errors
- **Missing Files**: Graceful handling of missing dependencies
- **Access Permissions**: Timeout and retry mechanisms
- **Path Resolution**: Cross-platform path handling

### Analysis Errors
- **Circular Dependencies**: Detection and resolution strategies
- **Invalid Syntax**: Robust parsing with error recovery
- **Missing Metadata**: Fallback identification methods

## Integration Points

### External Tools
- **Bluage Analysis**: Imports dependency data from external analysis
- **Maven Integration**: Works with existing Maven project structures
- **IDE Support**: Designed for integration with development environments

### Configuration Management
- **YAML Configuration**: Human-readable project settings
- **CSV Input**: Simple program list format
- **Command Line Interface**: Scriptable automation support

## Quality Assurance

### Validation Mechanisms
- **Dependency Verification**: Ensures all required dependencies are included
- **Build Validation**: Verifies generated modules can be built
- **Circular Dependency Detection**: Prevents infinite loops in analysis

### Logging and Monitoring
- **Comprehensive Logging**: Detailed analysis progress tracking
- **Debug Mode**: Enhanced logging for troubleshooting
- **Error Reporting**: Clear error messages with context

This technical architecture enables the tool to handle large, complex Java codebases while maintaining accuracy and performance in the splitting process.