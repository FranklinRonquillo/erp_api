package co.com.flexiespumas.erp.enums.profiles;

public enum ProfileFieldValuesEnum {
    GENDER("Sexo"),
    CIVILSTATUS("Estado civil"),
    ZIPCODE("store_zipcode"),
    GEOREFERNCE("store_georefence_distance"),
    LATITUDE("store_latitude"),
    LONGITUDE("store_longitude"),
    COUNTRY("store_country_name"),
    STATE("store_state_name"),
    CITY("store_city_name");

    private final String value;

    ProfileFieldValuesEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}