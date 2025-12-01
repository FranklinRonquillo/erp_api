package co.com.flexiespumas.erp.responses.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Respuesta genérica para servicios y controladores.
 * Incluye el contenido, un mensaje y el estado de éxito.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DefaultResponse<T> {

    private T data;
    private String message;
    private boolean success;

    // Constructores de conveniencia
    public DefaultResponse(T data) {
        this.data = data;
        this.success = true;
    }

    public DefaultResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    public static <T> DefaultResponse<T> success(T data) {
        return new DefaultResponse<>(data, "Operación exitosa", true);
    }

    public static <T> DefaultResponse<T> error(String message) {
        return new DefaultResponse<>(null, message, false);
    }
}
