package co.com.flexiespumas.erp.enums.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SubjectMessageEnum {
    ACTIVATION_ACCOUNT("Servicios - Activación de cuenta"),
    RECOVERY_ACCOUNT("Servicios - Recuperación de cuenta"),
    REACTIVATION_ACCOUNT("Servicios - Reactivación de cuenta"),
    ERROR_DEACTIVATION_ACCOUNT("Servicios - Error en desactivacion de perfiles");

    private final String value;

}
