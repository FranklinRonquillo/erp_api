package co.com.flexiespumas.erp.enums.utils;

public enum TemplateNamesEnum {
    STANDARIZATION_ID("standarizationId"),
    ACTIVATION_ACCOUNT("activationAccount"),
    ACTIVATION_EXTERNAL_ACCOUNT("activationExternalAccount");

    private final String value;

    TemplateNamesEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}