package co.com.flexiespumas.erp.enums.utils;

public enum ContentMessageEnum {
    USERNAME_CODE("USERNAME_CODE"),
    EMAIL("EMAIL"),
    CODE("CODE"),
    USER_RECOVERY("Su correo para acceder a la plataforma de HR+ \n es: EMAIL . Su ID de macropay es: USERNAME_CODE"),
    CHECK_CODE("Su código de verificación es: CODE");

    private final String message;

    ContentMessageEnum(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public static String getUserRecoveryMessageMobile(String email, String usernameCode) {
        return USER_RECOVERY.getMessage().replace(EMAIL.getMessage(), email).replace(USERNAME_CODE.getMessage(), usernameCode);
    }

    public static String getUserRecoveryMessageEmail(String email, String usernameCode) {
        return "<p>" + USER_RECOVERY.getMessage().replace(EMAIL.getMessage(), email).replace(USERNAME_CODE.getMessage(), usernameCode) + "</p>";
    }

    public static String getCheckCodeMessageMobile(String checkCode) {
        return CHECK_CODE.getMessage().replace(CODE.getMessage(), checkCode);
    }

    public static String getCheckCodeMessageEmail(String checkCode) {
        return "<p>" + CHECK_CODE.getMessage().replace(CODE.getMessage(), checkCode) + "</p>";
    }
}
