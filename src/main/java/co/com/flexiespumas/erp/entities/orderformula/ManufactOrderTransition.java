package co.com.flexiespumas.erp.entities.orderformula;

import co.com.flexiespumas.erp.entities.user.Users;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "manufacture_order_transitions")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ManufactOrderTransition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(cascade = { CascadeType.MERGE }, optional = false, targetEntity = ManufactOrderStatus.class)
    @JoinColumn(name = "origin_status_id", nullable = false)
    private ManufactOrderStatus originStatus;
    @ManyToOne(cascade = { CascadeType.MERGE }, optional = false, targetEntity = ManufactOrderStatus.class)
    @JoinColumn(name = "destination_status_id", nullable = false)
    private ManufactOrderStatus destinationStatus;
    @ManyToOne(cascade = CascadeType.MERGE, optional = false, targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;
    @ManyToOne(cascade = CascadeType.MERGE, optional = false, targetEntity = ManufactOrder.class)
    @JoinColumn(name = "manufacture_order_id", nullable = false)
    private ManufactOrder manufactOrder;
    private String description;
    @JoinColumn(name = "created_at")
    private LocalDateTime createdAt;
}
