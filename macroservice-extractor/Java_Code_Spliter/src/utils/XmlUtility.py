import xml.etree.ElementTree as ET


def get_or_create(parent: ET.Element, tag: str, name_space:dict) -> ET.Element:
    child = parent.find(f"m:{tag}", name_space)
    if child is None:
        child = ET.SubElement(parent, tag)
    return child
