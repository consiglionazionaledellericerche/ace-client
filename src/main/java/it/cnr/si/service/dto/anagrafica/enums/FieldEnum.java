package it.cnr.si.service.dto.anagrafica.enums;

public enum FieldEnum {
	ID("id"), 
	TEXT("text"),
	VALUE("value"),
	TYPE("type");
	
	private final String value;

	private FieldEnum(String value) {
		this.value = value;
	}

	public String value() {
		return value;
	}
}
