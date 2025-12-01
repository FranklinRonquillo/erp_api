package co.com.flexiespumas.erp.enums.exceptions;

public enum ValidMessageEnum {
    FIELD_REQUIRED("The field is required"),
    FIELD_NOT_UNIQUE("The field is not unique"),
    FIELD_MIN_CHAR_REQUIRED("The field is less than the minimum number of characters"),
    FIELD_MAX_CHAR_REQUIRED("The field is greater than the maximum number of characters"),
    FIELD_MIN_NUMBER("The field is less than the minimum number"),
    FIELD_MAX_NUMBER("The field is greater than the maximum number"),
    FIELD_INVALID("The field is invalid"),
    FIELD_MAX_SIZE("The file size is larger than the maximum file size allowed"),
    FIELD_TYPE_VALID("The file type is not valid"),
    CANNOT_DEACTIVE_IN_USE("Cannot be deactivated because it is in use"),
    FIELD_MAX_RANGE("The field is greater than the maximum date range"),
    FIELD_MAX_DATE("The field is greater than the maximum date allowed"),
    FIELD_MIN_HOUR("The field is less than the minimum hour allowed"),
    FIELD_MAX_HOUR("The field is greater than the maximum hour allowed"),
    GEOGRAPHIC_STRUCT_INVALID("The geographic structure does not comply with the predefined structure"),
    GEOGRAPHIC_STRUCT_DEFINED("A geographic structure has already been defined"),
    FIELD_MIN_CURRENCY("The field is less than the minimum currency"),
    FIELD_MAX_CURRENCY("The field is greater than the maximum currency"),
    CODE("The code already exist"),
    DENOMINATION("The denomination already exist"),
    MAX_POSIBLE_POSITION("The value exceeds the maximum possible position"),
    FIELD_GEOG_CANNOT_EDITED("The field geographic structure cannot be edited");


    private final String message;

    ValidMessageEnum(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
