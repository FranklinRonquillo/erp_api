package co.com.flexiespumas.erp.enums.profiles;

public enum ProfileStatusEnum {
    ACTIVE(1L, "active"),
    DRAFT(2L, "draft"),
    FIRED(3L, "fired"),
    SUSPENDED(4L, "suspended");

    private final Long profileStatusId;
    private final String value;

    ProfileStatusEnum(Long profileStatusId, String value) {
        this.profileStatusId = profileStatusId;
        this.value = value;
    }

    public static Long getProfileStatusIdByValue(String value) {
        for (ProfileStatusEnum mod : values()) {
            if (mod.getValue().equalsIgnoreCase(value)) {
                return mod.getProfileStatusId();
            }
        }
        return null;
    }

    public static String getValueByProfileStatusId(Long profileStatusId) {
        for (ProfileStatusEnum mod : values()) {
            if (mod.getProfileStatusId().equals(profileStatusId)) {
                return mod.getValue();
            }
        }
        return null;
    }

    public String getValue() {
        return value;
    }

    public Long getProfileStatusId() {
        return profileStatusId;
    }

}
