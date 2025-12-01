package co.com.flexiespumas.erp.request.worker;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
public class ResultProductRequest {
    @NotNull(message = "The productId cannot be null")
    private Long productId;
    @NotNull(message = "The quantity cannot be null")
    private Long quantity;
    @NotBlank(message = "The batcheCode cannot be empty or null")
    private String batcheCode;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate expirationBatcheDate;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public String getBatcheCode() {
        return batcheCode;
    }

    public void setBatcheCode(String batcheCode) {
        this.batcheCode = batcheCode;
    }

    public LocalDate getExpirationBatcheDate() {
        return expirationBatcheDate;
    }

    public void setExpirationBatcheDate(LocalDate expirationBatcheDate) {
        this.expirationBatcheDate = expirationBatcheDate;
    }
}
