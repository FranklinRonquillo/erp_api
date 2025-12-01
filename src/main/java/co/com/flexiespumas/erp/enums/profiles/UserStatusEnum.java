package co.com.flexiespumas.erp.enums.profiles;

public enum UserStatusEnum {
    ACTIVE(1L, "active"),
    INACTIVE(2L, "inactive"),
    LOCKED(3L, "locked"),
    SUSPENDED(4L, "suspended");

    private final Long userStatusId;
    private final String value;

    UserStatusEnum(Long userStatusId, String value) {
        this.userStatusId = userStatusId;
        this.value = value;
    }

    public static Long getUserStatusIdByProfileId(String value) {
        for (UserStatusEnum mod : values()) {
            if (mod.getValue().equalsIgnoreCase(value)) {
                return mod.getUserStatusId();
            }
        }
        return null;
    }

    public static String getValueByUserStatusId(Long profileStatusId) {
        for (UserStatusEnum mod : values()) {
            if (mod.getUserStatusId().equals(profileStatusId)) {
                return mod.getValue();
            }
        }
        return null;
    }

    public static Long getValueByProfileStatusId(Long profileStatusId) {
        switch (profileStatusId.intValue()) {
            case 1:
                return ACTIVE.getUserStatusId();
            case 2, 3:
                return INACTIVE.getUserStatusId();
            case 4:
                return SUSPENDED.getUserStatusId();
            default:
                return null;
        }
    }

    public String getValue() {
        return value;
    }

    public Long getUserStatusId() {
        return userStatusId;
    }
}
