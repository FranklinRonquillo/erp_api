package co.com.flexiespumas.erp.enums.utils;

public enum MethodEnum {
    GET("GET", "read"),
    POST("POST", "create"),
    PUT("PUT", "update"),
    DELETE("DELETE", "delete"),
    PATCH("PATCH", "update");

    private final String method;
    private final String value;

    MethodEnum(String method, String value) {
        this.method = method;
        this.value = value;
    }

    public static String getValueMthod(String method) {
        for (MethodEnum met : values()) {
            if (met.getMethod().equalsIgnoreCase(method)) {
                return met.getValue();
            }
        }
        return null;
    }

    public String getValue() {
        return value;
    }

    public String getMethod() {
        return method;
    }
}
