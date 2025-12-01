package co.com.flexiespumas.erp.entities.orderformula;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "manufacture_order_status")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
// @Proxy(lazy = false)
public class ManufactOrderStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @JoinColumn(name = "is_active")
    private boolean isActive;
}
