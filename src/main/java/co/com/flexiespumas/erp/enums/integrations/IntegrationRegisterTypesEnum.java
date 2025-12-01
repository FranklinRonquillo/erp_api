package co.com.flexiespumas.erp.enums.integrations;

public enum IntegrationRegisterTypesEnum {
    AUTOMATIC(1L, "Automático"),
    MANUAL(2L, "Manual");

    private final Long integRegTypeId;
    private final String value;

    IntegrationRegisterTypesEnum(Long integRegTypeId, String value) {
        this.integRegTypeId = integRegTypeId;
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public Long getIntegRegTypeId() {
        return integRegTypeId;
    }
}