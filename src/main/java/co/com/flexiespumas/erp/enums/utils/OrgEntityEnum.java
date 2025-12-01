package co.com.flexiespumas.erp.enums.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrgEntityEnum {
    COMPANY(1L, 1L, "Empresa", 1L),
    REGION(2L, 1L, "Region", 2L),
    DIVISION(3L, 1L, "Division", 3L),
    ZONE(4L, 1L, "Zona", 4L),
    AREA(5L, 2L, "Area", 1L),
    SUBAREA(6L, 2L, "Subarea", 2L),
    DEPARTMENT(7L, 2L, "Departamento", 3L);

    private final Long id;
    private final Long orgEntityTypeId;
    private final String name;
    private final Long depth;

}
