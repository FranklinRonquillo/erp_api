package co.com.flexiespumas.erp.request.transaction;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillRequest {

    @NotNull(message = "The bill code cannot be null")
    private String code;

    private String description;

    private Double iva;

    private Double discount;
    @NotNull(message = "The bill client id cannot be null")
    private Long clientId;

    private Long billStatusId;

    private Long billTypeId;

    private Long transactionId;

    private Double subtotal;
}
