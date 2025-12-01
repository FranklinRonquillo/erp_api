package co.com.flexiespumas.erp.enums.utils;

public enum DateFormatEnum {
    DD_MM_YYYY("dd/MM/yyyy"),
    YYYY_MM_DD_HH_MM_A("yyyy-MM-dd hh:mm a"),
    YYYY_MM_DD_HH_MM_SS("yyyy-MM-dd HH:mm:ss"),
    DD_MM_YYYY_HH_MM_A("dd/MM/yyyy hh:mm a");

    private final String value;

    DateFormatEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
