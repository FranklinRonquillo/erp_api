package co.com.flexiespumas.erp.enums.utils;

import lombok.Getter;

@Getter
public enum StatusEnum {
    ACTIVE(1L, "Activo"),
    INACTIVE(2L, "Inactivo"),
    DRAFT(3L, "Borrador"),
    ;

    private final Long id;
    private final String name;

    StatusEnum(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
