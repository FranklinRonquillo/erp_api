package co.com.flexiespumas.erp.entities.integrations;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@EqualsAndHashCode
@NoArgsConstructor
@Entity
@Table(name = "integration_profile_solicitude",
        indexes = {
                @Index(name = "idx_integration_profile_solicitude_solicitude_date", columnList = "solicitude_date")
        })
public class IntegrationProfilesSolicitude {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "solicitude_date", nullable = false)
    private LocalDateTime solicitudeDate;
}