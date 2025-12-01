package co.com.flexiespumas.erp.enums.utils;

public enum ServAttributes {
    USER_LOGGED("userLogged"),
    AUTHORIZATION("Authorization");

    private final String value;

    ServAttributes(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
