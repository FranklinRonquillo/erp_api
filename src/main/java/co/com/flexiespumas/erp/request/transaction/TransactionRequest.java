package co.com.flexiespumas.erp.request.transaction;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionRequest {
    private Long providerId; // entrada
    private Long clientId; // salida
    @NotNull(message = "The unitAmount cannot be null")
    private Double unitAmount; // salida //entrada
    @NotNull(message = "The quantity cannot null")
    private Long quantity; // salida //entrada
    private String description; // salida //entrada
    @NotBlank(message = "The batcheCode cannot be empty or null")
    private String batcheCode; // salida //entrada
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate expirationBatcheDate; // entrada
    private MultipartFile evidenceUrl; // salida //entrada
    private Long transactionTypeId;

    @NotNull(message = "The bill code cannot be null")
    private String code;

    private Double iva;

    private Double discount;
}
