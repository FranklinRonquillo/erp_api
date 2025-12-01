package co.com.flexiespumas.erp.enums.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ValidUserUatEnum {
    USER_000("003072", "macropaynelumbo5@gmail.com"),
    USER_0001("003073", "macropaynelumbo6@gmail.com"),
    USER_0002("003050", "macropaynelumbo3@gmail.com"),
    USER_0003("003051", "macropaynelumbo4@gmail.com"),
    ;

    private final String usernameCode;
    private final String email;

    public static boolean getValidUserUatEnum(String usernameCode) {
        for (ValidUserUatEnum validUserUatEnum : values()) {
            if (validUserUatEnum.getUsernameCode().equals(usernameCode) || validUserUatEnum.getEmail().equals(usernameCode)) {
                return true;
            }
        }
        return false;
    }
}
