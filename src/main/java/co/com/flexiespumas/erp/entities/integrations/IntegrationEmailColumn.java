package co.com.flexiespumas.erp.entities.integrations;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Entity
@Table(name = "integration_email_columns",
        indexes = {
                @Index(name = "idx_integration_email_columns_integration_email_entity_id", columnList = "integration_email_entity_id"),
                @Index(name = "idx_integration_email_columns_label", columnList = "label"),
                @Index(name = "idx_integration_email_columns_name", columnList = "name")
        })
public class IntegrationEmailColumn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonBackReference
    @ManyToOne()
    @JoinColumn(name = "integration_email_entity_id")
    private IntegrationEmailEntity integrationEmailEntity;

    @Column(length = 50)
    private String label;

    @Column(length = 50)
    private String name;
    
    @Column(length = 50)
    private String header;

}