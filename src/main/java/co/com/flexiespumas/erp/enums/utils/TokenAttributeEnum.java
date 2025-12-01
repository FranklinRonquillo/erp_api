package co.com.flexiespumas.erp.enums.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum TokenAttributeEnum {
    EMAIL("email"),
    USER_ID("userId"),
    ROLE_ID("roleId"),
    USERNAME_CODE("usernameCode"),
    PROFILE_ID("profileId"),
    MOBILE("mobile"),
    USER_TYPE_ID("userTypeId"),
    VALID("valid"),
    SCHEDULED("scheduled");

    private final String value;

}
