package co.com.flexiespumas.erp.enums.exceptions;

import lombok.Getter;

@Getter
public enum OtherExceptionEnum {

    MIN_CHAR_3(ExceptionEnum.VALIDATION_EXCEPTION.getCode(), ExceptionEnum.VALIDATION_EXCEPTION.getValue(), "The minimum size of the string is 3 characters");

    private final String code;
    private final String value;

    private final String message;

    OtherExceptionEnum(String code, String value, String message) {
        this.code = code;
        this.value = value;
        this.message = message;
    }

}
