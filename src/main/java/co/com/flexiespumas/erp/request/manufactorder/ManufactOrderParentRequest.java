package co.com.flexiespumas.erp.request.manufactorder;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class ManufactOrderParentRequest {
    @NotNull(message = "The field manufactOrderParentId is mandatory")
    private Long manufactOrderParentId;
    @NotNull(message = "The field manufactOrderProductId is mandatory")
    private Long manufactOrderProductId;

    public Long getManufactOrderParentId() {
        return manufactOrderParentId;
    }

    public void setManufactOrderParentId(Long manufactOrderParentId) {
        this.manufactOrderParentId = manufactOrderParentId;
    }

    public Long getManufactOrderProductId() {
        return manufactOrderProductId;
    }

    public void setManufactOrderProductId(Long manufactOrderProductId) {
        this.manufactOrderProductId = manufactOrderProductId;
    }
}
