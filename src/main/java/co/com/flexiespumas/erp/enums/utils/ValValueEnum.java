package co.com.flexiespumas.erp.enums.utils;

public enum ValValueEnum {

    ORG_ENTITY_DETAIL_IDS("orgEntityDetailIds");
    private final String value;

    ValValueEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}