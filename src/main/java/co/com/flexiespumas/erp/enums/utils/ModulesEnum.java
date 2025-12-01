package co.com.flexiespumas.erp.enums.utils;

public enum ModulesEnum {
    EMPTY(0L, ""),
    USERS(1L, "users"),
    ROLES(2L, "roles"),
    USER_GROUPS(3L, "user_groups"),
    ASSIGN_GROUPS(4L, "assign_groups"),
    WORK_PERIODS(5L, "work_periods"),
    SOLICITATION_CATALOGUES(6L, "solicitation_catalogs"),
    CATALOGUES(7L, "catalogs"),
    SETTINGS(8L, "settings"),
    EVENT_DATES(9L, "event_dates"),
    ORG_ENTITIES(10L, "org_entities"),
    ORG_ENTITY_RELATIONSHIPS(11L, "org_entities_relationships"),
    COST_CENTERS(12L, "cost_centers"),
    COMPENSATION_TABS(13L, "compensations_tabs"),
    STORES(14L, "stores"),
    COMPENSATION_CATEGORIES(15L, "compensation_categories"),
    WORK_POSITIONS(16L, "work_positions"),
    WORK_POSITION_CATEGORIES(17L, "work_position_categories"),
    PROFILE_SECTIONS(18L, "profile_sections"),
    SOLICITATION_PROFILES(19L, "solicitation_profiles"),
    PROFILE_DIRECTORIES(20L, "profile_directories"),
    DEBTORS(21L, "debtors"),
    ID_STANDARDIZATION(27L, "id_standardization"),
    TAGS(105L, "tags"),
    ;

    private final Long moduleId;
    private final String value;

    ModulesEnum(Long moduleId, String value) {
        this.moduleId = moduleId;
        this.value = value;
    }

    public Long getModuleId() {
        return moduleId;
    }


    public String getValue() {
        return value;
    }
}
