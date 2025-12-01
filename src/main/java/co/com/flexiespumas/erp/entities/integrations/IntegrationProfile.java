package co.com.flexiespumas.erp.entities.integrations;

import co.com.flexiespumas.erp.entities.audit.Audit;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@AllArgsConstructor
@EqualsAndHashCode
@Entity
@Table(name = "integration_profiles",
        indexes = {
                @Index(name = "idx_integration_profiles_profile_id", columnList = "profile_id"),
                @Index(name = "idx_integration_profiles_integration_id", columnList = "integration_id"),
                @Index(name = "idx_integration_profiles_external_id", columnList = "external_id"),
                @Index(name = "idx_integration_profiles_optional_external_id", columnList = "optional_external_id"),
                @Index(name = "idx_integration_profiles_integration_profile_status_id", columnList = "integration_profile_status_id"),
                @Index(name = "idx_integration_profiles_registry_error", columnList = "registry_error"),
                @Index(name = "idx_integration_profiles_integration_profile_solicitude_id", columnList = "integration_profile_solicitude_id")
        })
public class IntegrationProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = CascadeType.REFRESH, optional = false, targetEntity = Profile.class)
    @JoinColumn(name = "profile_id", nullable = false)
    private Profile profile;

    @ManyToOne(cascade = CascadeType.REFRESH, optional = false, targetEntity = Integration.class)
    @JoinColumn(name = "integration_id", nullable = false)
    private Integration integration;

    @Column(name = "external_id", length = 100)
    private String externalId;

    @Column(name = "optional_external_id", length = 100)
    private String optionalExternalId;

    @ManyToOne(cascade = CascadeType.REFRESH, optional = false, targetEntity = IntegrationProfileStatus.class)
    @JoinColumn(name = "integration_profile_status_id", nullable = false)
    private IntegrationProfileStatus status;

    @Column(name = "registry_error", length = 1000)
    private String registryError;

    @ManyToOne(cascade = CascadeType.REFRESH, targetEntity = IntegrationProfilesSolicitude.class)
    @JoinColumn(name = "integration_profile_solicitude_id")
    private IntegrationProfilesSolicitude solicitude;

    @Embedded
    private Audit audit;

    public IntegrationProfile() {
        this.audit = new Audit();
    }
}