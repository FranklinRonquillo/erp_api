package co.com.flexiespumas.erp.enums.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PublicPath {
    ERROR("/error"),
    LOGIN("/login"),
    AUTH("/auth"),
    DOCS("/docs"),
    SWAGGER("/swagger-ui/"),
    TEST("/test"),
    VALID_ACCESS("/valid-access");

    private final String value;


    public static boolean containValue(String findValue) {
        for (PublicPath path : values()) {
            if (findValue.contains(path.value)) {
                return true;
            }
        }
        return false;
    }
}
