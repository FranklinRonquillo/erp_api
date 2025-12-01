package co.com.flexiespumas.erp.entities.orderformula;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "manufacture_orders_history")

@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ManufactOrderHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime createdAt;
    private int executions;
    @Column(name = "manufacture_order_type")
    @JdbcTypeCode(value = SqlTypes.JSON)
    private Object manufactOrderType;
    @Column(name = "manufacture_order_status")
    @JdbcTypeCode(value = SqlTypes.JSON)
    private Object manufactOrderStatus;
    @Column(name = "manufacture_order_schedule")
    @JdbcTypeCode(value = SqlTypes.JSON)
    private Object manufactOrderSchedule;
    @Column(name = "inventory_affection")
    @JdbcTypeCode(value = SqlTypes.JSON)
    private Object inventoryAffection;
}
