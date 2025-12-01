package co.com.flexiespumas.erp.entities.integrations;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "integration_org_entities_details",
        indexes = {
                @Index(name = "idx_integration_org_entities_details_integration_id", columnList = "integration_id"),
                @Index(name = "idx_integration_org_entities_details_org_entities_detail_id", columnList = "org_entities_detail_id"),
                @Index(name = "idx_integration_org_entities_details_org_entity_type_id", columnList = "org_entity_type_id")
        })
public class IntegrationOrgEntityDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = CascadeType.ALL, targetEntity = Integration.class, optional = false)
    @JoinColumn(name = "integration_id", nullable = false)
    private Integration integration;

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb", name = "org_entities_detail_id", nullable = false)
    private Map<String, Object> orgEntitesDetailIds;

    @Column(name = "org_entity_type_id", nullable = false)
    private Long orgEntityTypeId;
}