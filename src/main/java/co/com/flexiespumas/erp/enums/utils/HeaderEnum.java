package co.com.flexiespumas.erp.enums.utils;

public enum HeaderEnum {

    FILENAME("filename="),
    ATTACHMENT("attachment;"),
    CONTENT_DISPOSITION("Content-Disposition");
    private final String value;

    HeaderEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}