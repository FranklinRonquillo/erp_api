package co.com.flexiespumas.erp.enums.utils;

import lombok.Getter;

@Getter
public enum FieldTypeEnum {
    TEXT(1L, "text"),
    NUMBER(2L, "number"),
    BINARY(3L, "binary"),
    CATALOGUE(4L, "catalog"),
    CURRENCY(5L, "currency"),
    DATE(6L, "date"),
    EMAIL(7L, "email"),
    PHONE(8L, "phone"),
    HOUR(9L, "hour"),
    FILE(10L, "file"),
    GEOGRAPIC_LOCATION(11L, "geographic_location");

    private final Long fieldTypeId;
    private final String value;

    FieldTypeEnum(Long fieldTypeId, String value) {
        this.fieldTypeId = fieldTypeId;
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public Long getFieldTypeId() {
        return fieldTypeId;
    }

    public static Long getProfileStatusIdByValue(String value) {
        for (FieldTypeEnum mod : values()) {
            if (mod.getValue().equalsIgnoreCase(value)) {
                return mod.getFieldTypeId();
            }
        }
        return null;
    }

    public static String getValueByProfileStatusId(Long fieldTypeId) {
        for (FieldTypeEnum mod : values()) {
            if (mod.getFieldTypeId().equals(fieldTypeId)) {
                return mod.getValue();
            }
        }
        return null;
    }
}
