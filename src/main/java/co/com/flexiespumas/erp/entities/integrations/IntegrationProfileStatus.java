package co.com.flexiespumas.erp.entities.integrations;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@EqualsAndHashCode
@NoArgsConstructor

@Entity
@Table(name = "integration_profile_status",
        indexes = {
                @Index(name = "idx_integration_profile_status_name", columnList = "name")
        })
public class IntegrationProfileStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255, nullable = false)
    private String name;
}