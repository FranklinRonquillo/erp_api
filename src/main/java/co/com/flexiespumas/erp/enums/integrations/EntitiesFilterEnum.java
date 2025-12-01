package co.com.flexiespumas.erp.enums.integrations;

public enum EntitiesFilterEnum {

    WORKPOSITIONS("workPositions"),
    WORKPOSITIONCATEGORIES("workPositionCategories"),
    STORES("stores"),
    
    ID("id"),
    DENOMINATION("denomination");



    private final String value;

    EntitiesFilterEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}