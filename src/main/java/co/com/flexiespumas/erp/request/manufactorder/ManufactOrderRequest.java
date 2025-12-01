package co.com.flexiespumas.erp.request.manufactorder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class ManufactOrderRequest {
    @Min(value = 1, message = " the executions must be greater than or equals to 1")
    private int executions;
    @NotNull(message = "The field manufactOrderTypeId is mandatory")
    private Long manufactOrderTypeId;
    @NotNull(message = "The field formulaId is mandatory")
    private Long formulaId;
    @Valid
    private ManufactOrderFrecRequest frecuency;
    private Long inventoryAffectionId;
    private ManufactOrderParentRequest parentOrder;

    public int getExecutions() {
        return executions;
    }

    public void setExecutions(int executions) {
        this.executions = executions;
    }

    public Long getManufactOrderTypeId() {
        return manufactOrderTypeId;
    }

    public void setManufactOrderTypeId(Long manufactOrderTypeId) {
        this.manufactOrderTypeId = manufactOrderTypeId;
    }

    public Long getFormulaId() {
        return formulaId;
    }

    public void setFormulaId(Long formulaId) {
        this.formulaId = formulaId;
    }

    public ManufactOrderFrecRequest getFrecuency() {
        return frecuency;
    }

    public void setFrecuency(ManufactOrderFrecRequest frecuency) {
        this.frecuency = frecuency;
    }

    public Long getInventoryAffectionId() {
        return inventoryAffectionId;
    }

    public void setInventoryAffectionId(Long inventoryAffectionId) {
        this.inventoryAffectionId = inventoryAffectionId;
    }

    public ManufactOrderParentRequest getParentOrder() {
        return parentOrder;
    }

    public void setParentOrder(ManufactOrderParentRequest parentOrder) {
        this.parentOrder = parentOrder;
    }

}
