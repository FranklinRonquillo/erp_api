package co.com.flexiespumas.erp.enums.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RegexEnum {

    EMAIL_REGEX("^[^@]+@[^@]+\\.[^@]+$"),
    URL_REGEX("^https?:\\/\\/((?:[\\w-]+\\.)+[\\w-]+|(?:\\d{1,3}\\.){3}\\d{1,3})(:\\d+)?(\\/[^\\s]*)?$");


    private final String value;
}