package co.com.flexiespumas.erp.entities.integrations;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import co.com.flexiespumas.erp.entities.audit.Audit;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Entity
@Table(name = "integration_profiles_historic",
        indexes = {
                @Index(name = "idx_integration_profiles_historic_integration_profile_id", columnList = "integration_profile_id"),
                @Index(name = "idx_integration_profiles_historic_profile_id", columnList = "profile_id"),
                @Index(name = "idx_integration_profiles_historic_integration_id", columnList = "integration_id"),
                @Index(name = "idx_integration_profiles_historic_external_id", columnList = "external_id"),
                @Index(name = "idx_integration_profiles_historic_optional_external_id", columnList = "optional_external_id"),
                @Index(name = "idx_integration_profiles_historic_integration_profile_status_id", columnList = "integration_profile_status_id"),
                @Index(name = "idx_integration_profiles_historic_registry_error", columnList = "registry_error"),
                @Index(name = "idx_integration_profiles_historic_solicitude_id", columnList = "integration_profile_solicitude_id")
        })
public class IntegrationProfileHistoric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "integration_profile_id")
    private Long integrationProfileId;

    @Column(name = "profile_id", nullable = false)
    private Long profileId;

    @Column(name = "integration_id", nullable = false)
    private Long integrationId;

    @Column(name = "external_id", length = 100)
    private String externalId;

    @Column(name = "optional_external_id", length = 100)
    private String optionalExternalId;

    @Column(name = "integration_profile_status_id", nullable = false)
    private Long statusId;

    @Column(name = "registry_error", length = 1000)
    private String registryError;

    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = IntegrationProfilesSolicitude.class)
    @JoinColumn(name = "integration_profile_solicitude_id", nullable = false)
    private IntegrationProfilesSolicitude solicitude;

    @Embedded
    private Audit audit;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    public IntegrationProfileHistoric(IntegrationProfile integrationProfile) {
        this.integrationProfileId = integrationProfile.getId();
        this.profileId = integrationProfile.getProfile().getId();
        this.integrationId = integrationProfile.getIntegration().getId();
        this.externalId = integrationProfile.getExternalId();
        this.optionalExternalId = integrationProfile.getOptionalExternalId();
        this.statusId = integrationProfile.getStatus().getId();
        this.registryError = integrationProfile.getRegistryError();
        this.solicitude = integrationProfile.getSolicitude();
        this.audit = integrationProfile.getAudit();
    }
}