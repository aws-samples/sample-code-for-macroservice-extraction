from dataclasses import dataclass, field

from dataClass.Split import Split


@dataclass
class SubmoduleSplitResult:
    domain_splits: dict[str, Split] = field(default_factory=dict)
    shared_entity_classes: set[str] = field(default_factory=set)
    shared_service_classes: set[str] = field(default_factory=set)
    all_daos: set[str] = field(default_factory=set)
    generated_modules: list[str] = field(default_factory=list)
