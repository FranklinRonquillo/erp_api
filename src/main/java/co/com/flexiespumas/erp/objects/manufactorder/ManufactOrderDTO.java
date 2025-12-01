package co.com.flexiespumas.erp.objects.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.*;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ManufactOrderDTO {
    private Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime executedAt;
    private int executions;
    private ManufactOrderStatus manufactOrderStatus;
//    @JsonIgnore
//    private ManufactOrderStatus previousManufactOrderStatus;
    private ManufactOrderSchedule manufactOrderSchedule;
    private InventoryAffection inventoryAffection;
    private ManufactOrder parent;

    public ManufactOrderDTO(ManufactOrder manufactOrder) {
        this.id = manufactOrder.getId();
        this.createdAt = manufactOrder.getCreatedAt();
        this.updatedAt = manufactOrder.getUpdatedAt();
        this.executedAt = manufactOrder.getExecutedAt();
        this.executions = manufactOrder.getExecutions();
        this.manufactOrderStatus = manufactOrder.getManufactOrderStatus();
//        this.previousManufactOrderStatus = manufactOrder.getPreviousManufactOrderStatus();
        this.manufactOrderSchedule = manufactOrder.getManufactOrderSchedule();
        this.inventoryAffection = manufactOrder.getInventoryAffection();
        this.parent = manufactOrder.getParent();
    }
}
