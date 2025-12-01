package co.com.flexiespumas.erp.enums.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RoleEnum {

    SUPERADMIN(11L, "SuperAdministrador"),
    RECRUITMENT(12L, "Contrataciones"),
    PAYROLL(13L, "Nóminas"),
    COMPENSATIONS(14L, "Compensaciones"),
    APPROVAL_MANAGER(15L, "Jefe Inmediato"),
    INCIDENTS(16L, "Incidencias"),
    PAYROLL_ANALYST_AND_SPECIALIST(17L, "Analista y especialista de nómina"),
    SPECIALIZED_SERVICE_PROVIDER(19L, "Proveedor de servicios especializados"),
    IT_ANALYST(20L, "Analista TI"),
    FLEET_ANALYST(21L, "Analista Flotilla"),
    PAYROLL_ANALYST_ACCOUNTS_RECEIVABLE(22L, "Analista Nomina Deudores"),
    IT_AREA_MANAGER(23L, "Jefe Jefe Area TI"),
    FLEET_AREA_MANAGER(24L, "Jefe Area Flotilla"),
    OPERATIONAL_AUDITOR(25L, "Auditor Operativo"),
    TRAVEL_COORDINATOR(26L, "Coordinador Viaticos"),
    ACCOUNTING(27L, "Contabilidad"),
    IMMEDIATE_PAYROLL_MANAGER_ACCOUNTS_RECEIVABLE(28L, "Jefe Inmediato Deudores"),
    REVENUE_COORDINATOR(29L, "Jefe Coordinador de Ingresos"),
    PAYROLL_ANALYST_ACCOUNTS_RECEIVABLE_AND_PAYROLL(30L, "Analista Nomina Deudores y Prenomina"),
    DEBT_CONFIGURATOR(31L, "Configurador de deudas"),
    PAYROLL_MANAGER_AND_PAYROLL_ADMINISTRATOR(32L, "Gerente y administrador de nómina"),
    AREA_ANALYST(33L, "Analista de área"),
    APPROVER(34L, "Aprobador"),
    AREA_COORDINATOR(35L, "Jefe Coordinador de Zona");

    private final Long roleId;
    private final String roleName;

}
