package co.com.flexiespumas.erp.enums.integrations;

public enum EntitiesEnum {

    PROFILES("profiles"),
    WORKPOSITIONCATEGORIES("work_position_categories"),
    WORKPOSITIONS("work_positions"),
    COSTCENTERS("cost_centers"),
    STORES("stores");

    private final String value;

    EntitiesEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}