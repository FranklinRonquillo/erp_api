package co.com.flexiespumas.erp.entities.integrations;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode

@Entity
@Table(name = "integration_email_entities",
        indexes = {
                @Index(name = "idx_integration_email_entities_label", columnList = "label"),
                @Index(name = "idx_integration_email_entities_name", columnList = "name")
        })

public class IntegrationEmailEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String label;

    @Column(length = 50)
    private String name;

    @JsonManagedReference
    @OneToMany(mappedBy = "integrationEmailEntity", cascade = CascadeType.ALL)
    private List<IntegrationEmailColumn> integrationEmailColumns;
}