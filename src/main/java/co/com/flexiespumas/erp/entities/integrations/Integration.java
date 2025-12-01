package co.com.flexiespumas.erp.entities.integrations;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Type;

import co.com.flexiespumas.erp.entities.audit.Audit;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.objects.utils.PhoneMask;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@EqualsAndHashCode

@Entity
@Table(name = "integrations", indexes = {
        @Index(name = "idx_integrations_name", columnList = "name"),
        @Index(name = "idx_integrations_platform_id", columnList = "platform_id"),
        @Index(name = "idx_integrations_integration_register_type_id", columnList = "integration_register_type_id"),
        @Index(name = "idx_integrations_responsible_id", columnList = "responsible_id"),
        @Index(name = "idx_integrations_notifications_profile_id", columnList = "notifications_profile_id"),
        @Index(name = "idx_integrations_external_names", columnList = "external_names"),
        @Index(name = "idx_integrations_external_surnames", columnList = "external_surnames"),
        @Index(name = "idx_integrations_external_phone", columnList = "external_phone"),
        @Index(name = "idx_integrations_external_email", columnList = "external_email"),
        @Index(name = "idx_integrations_secret_key", columnList = "secret_key"),
        @Index(name = "idx_integrations_endpoint", columnList = "endpoint"),
        @Index(name = "idx_integrations_is_external", columnList = "is_external"),
        @Index(name = "idx_integrations_entities_ids", columnList = "entities_ids")
})

public class Integration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false, unique = true)
    private String name;

    private String secretKey;

    @ManyToOne
    @JoinColumn(name = "platform_id")
    private Platform platform;

    @ManyToOne
    @JoinColumn(name = "integration_register_type_id")
    private IntegrationRegisterType integrationRegisterType;

    @ManyToOne
    @JoinColumn(name = "responsible_id")
    private Profile responsible;

    @ManyToOne
    @JoinColumn(name = "notifications_profile_id")
    private Profile notificationsProfile;

    @Column(length = 100, name = "external_names")
    private String externalNames;

    @Column(length = 100, name = "external_surnames")
    private String externalSurnames;

    @Type(JsonType.class)
    @Column(name = "external_phone", columnDefinition = "jsonb")
    private PhoneMask externalPhone;

    @Column(length = 100, name = "external_email")
    private String externalEmail;

    @Column(length = 255, name = "username", nullable = true)
    private String username;

    @Column(length = 255, name = "password", nullable = true)
    private String password;

    @Column(length = 255, name = "endpoint_log_in", nullable = true)
    private String endpointLogIn;

    @Column(length = 255)
    private String endpoint;

    @Column(name = "is_external")
    private Boolean isExternal;

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb", name = "entities_ids")
    private Map<String, Object> entitiesIds;

    @OneToMany(mappedBy = "integration", cascade = CascadeType.ALL)
    private List<IntegrationSelectedColumn> selectedColumns;

    @Embedded
    private Audit audit;

    public Integration() {
        this.audit = new Audit();
    }
}