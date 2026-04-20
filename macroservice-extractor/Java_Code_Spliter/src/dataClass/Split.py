from dataclasses import dataclass, field


@dataclass
class Split:
    main_groups : set[str] = field(default_factory=set)
    program_dependencies : dict[str,set[str]] = field(default_factory=dict)
    basic_program : set[str] = field(default_factory=set)
    web_dependencies : set[str] = field(default_factory=set)
    DAOs : set[str] = field(default_factory=set)

    
    def initiate_modules(self, modules : set[str]):
        for module in modules:
            self.program_dependencies[module] = set()
