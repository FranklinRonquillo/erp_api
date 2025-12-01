package co.com.flexiespumas.erp.enums.integrations;

public enum ValuesForExternalRequestEnum {

    USERNAME("username"),
    PASSWORD("password"),
    TOKEN("token"),
    AUTHORIZATION("Authorization"),
    BEARER("Bearer"),
    BASIC("Basic "),
    REGISTER_EMPLOYEES("registeredEmployees"),
    PLATFORM_KEYWORK("platformKeyword")
    ;

    private final String value;

    ValuesForExternalRequestEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}