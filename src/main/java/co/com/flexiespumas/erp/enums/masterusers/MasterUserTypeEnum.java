package co.com.flexiespumas.erp.enums.masterusers;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MasterUserTypeEnum {
    COLLABORATOR(1L, "Colaborador","CL","collaborator"),
    ITSM_TICKETS(2L, "Itsm","IT","itsm_tickets"),
    PROVIDERS(3L, "Proveedor","PR","providers");

    private final Long masterUserTypeId;
    private final String description;
    private final String keyword;
    private final String name;

}
