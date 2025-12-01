package co.com.flexiespumas.erp.entities.orderformula;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Proxy;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "manufacture_orders")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
@Proxy(lazy = false)
public class ManufactOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @Column(name = "executed_at")
    private LocalDateTime executedAt;
    private int executions;
    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.DETACH, CascadeType.REFRESH,
            CascadeType.REMOVE }, optional = false, targetEntity = ManufactOrderStatus.class)
    @JoinColumn(name = "manufacture_order_status_id", nullable = false)
    private ManufactOrderStatus manufactOrderStatus;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = ManufactOrderSchedule.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "manufacture_order_schedule_id", nullable = false)
    private ManufactOrderSchedule manufactOrderSchedule;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = InventoryAffection.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_affection_id", nullable = false)
    private InventoryAffection inventoryAffection;
    @ManyToOne(cascade = CascadeType.ALL, targetEntity = ManufactOrder.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private ManufactOrder parent;
}
