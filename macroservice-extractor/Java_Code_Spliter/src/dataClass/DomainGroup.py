from dataclasses import dataclass


@dataclass
class DomainGroup:
    domain_name: str
    programs: list[str]
