package co.com.flexiespumas.erp.enums.utils;

import lombok.Getter;

@Getter
public enum MobileControllersEnum {
    PROFILE_MOBILE("/profiles-mobile"),
    EVENT_DATE_MOBILE("/event-dates-mobile"),
    EVENT_TYPE_MOBILE("/event-types-mobile"),
    WORKED_HOLIDAYS_MOBILE("/worked-holidays-mobile"),
    WORKED_DAYS_OFF_MOBILE("/worked-days-off-mobile"),
    COST_CENTER_MOBILE("/cost-centers-mobile"),
    MODEL_NAME_MOBILE("/model-names-mobile"),
    ORG_ENTITIES_MOBILE("/organization-entities-mobile"),
    GROUP_MOBILE("/groups-mobile"),
    WORK_POSITION_MOBILE("/work-positions-mobile"),
    SOLICITATION_MOBILE("/solicitations-mobile"),
    ;

    private final String path;

    MobileControllersEnum(String value) {
        this.path = value;
    }

    public static boolean containValue(String findPath) {
        for (MobileControllersEnum path : values()) {
            if (findPath.contains(path.path)) {
                return true;
            }
        }
        return false;
    }

}
