package co.com.flexiespumas.erp.entities.masterusers;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.settings.Setting;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.objects.utils.AuthorizationObject;
import co.com.flexiespumas.erp.objects.utils.ModPermAuthObject;
import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "master_users", indexes = {
        @Index(name = "idx_master_users_email", columnList = "email"),
        @Index(name = "idx_master_users_username_code", columnList = "username_code"),
        @Index(name = "idx_master_users_is_superadmin", columnList = "is_superadmin"),
        @Index(name = "idx_master_users_user_status_id", columnList = "user_status_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MasterUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String name;
    private String password;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = MasterUserStatus.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_status_id", nullable = false)
    private MasterUserStatus userStatus;
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDate createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDate updatedAt;
    @ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private Users createdBy;
    @ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    private Users updatedBy;
    @Column(name = "username_code", unique = true)
    private String usernameCode;
    @ManyToOne(cascade = CascadeType.ALL, targetEntity = Setting.class)
    @JoinColumn(name = "settings_id")
    private Setting settings;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = MasterUserType.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "master_user_type_id", nullable = false)
    private MasterUserType masterUserType;
    private Long linkedEntityId;
    @Column(name = "is_superadmin", columnDefinition = "boolean default false")
    private boolean isSuperadmin;
    @Column(name = "code_requested_times", columnDefinition = "integer default 0")
    private int codeRequestedTimes;
    @Column(name = "expiration_code_date")
    private LocalDateTime expirationCodeDate;
    @Column(name = "request_attemps", columnDefinition = "integer default 0")
    private int requestAttemps;
     @Column(name = "password_attempts", columnDefinition = "integer default 0")
    private int passwordAttempts;
    @Type(JsonType.class)
    @Column(name = "authorization_object", columnDefinition = "jsonb")
    private AuthorizationObject authorizationObject;
    @Column(length = 1000)
    @JsonIgnore
    private String token;
    @Column(length = 1000)
    @JsonIgnore
    private String mobileToken;
    @Column(name = "check_code", length = 6)
    private String checkCode;

    @Transient
    @JsonIgnore
    private String rawPassword;

    public MasterUser(String email, MasterUserType masterUserType, String name, Long linkedEntityId,
            MasterUserStatus masterUserStatus, Users user, String rawPassword, String password,
            List<ModPermAuthObject> permissions) {
        this.email = email;
        this.name = name;
        this.linkedEntityId = linkedEntityId;
        this.masterUserType = masterUserType;
        this.rawPassword = rawPassword;
        this.password = password;
        this.userStatus = masterUserStatus;
        this.createdBy = user;
        this.authorizationObject = new AuthorizationObject(permissions);
    }
}
