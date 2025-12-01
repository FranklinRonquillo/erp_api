package co.com.flexiespumas.erp.entities.orderformula;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Proxy;

import java.time.LocalDate;

@Entity
@Table(name = "manufacture_order_schedules")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
@Proxy(lazy = false)
public class ManufactOrderSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "starts_at")
    private LocalDate startsAt;
    @Column(name = "ends_at")
    private LocalDate endsAt;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = ManufactOrderScheduleType.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "manufacture_order_schedule_type_id", nullable = false)
    private ManufactOrderScheduleType manufactOrderScheduleType;

}
