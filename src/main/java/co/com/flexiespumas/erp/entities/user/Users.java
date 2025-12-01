package co.com.flexiespumas.erp.entities.user;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.settings.Setting;
import jakarta.persistence.*;
import lombok.*;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users", indexes = {
        @Index(name = "idx_users_email", columnList = "email"),
        @Index(name = "idx_users_username_code", columnList = "username_code"),
        @Index(name = "idx_users_is_superadmin", columnList = "is_superadmin"),
        @Index(name = "idx_users_user_status_id", columnList = "user_status_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column(nullable = false, unique = true)
    private String email;
    private String password;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = PersonalIdType.class)
    @JoinColumn(name = "personal_id_type_id")
    private PersonalIdType personalIdType;
    @Column(name = "personal_id")
    private String personalId;
    @ManyToOne(cascade = CascadeType.ALL, targetEntity = Setting.class)
    @JoinColumn(name = "settings_id")
    private Setting settings;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = UserStatus.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_status_id", nullable = false, columnDefinition = "integer default 1")
    private UserStatus userStatus;

    @Column(name = "is_superadmin", columnDefinition = "boolean default false")
    private boolean isSuperadmin;
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDate createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDate updatedAt;
    @ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler", "createdBy" })
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Users createdBy;
    @ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler", "updatedBy" })
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Users updatedBy;
    @Column(name = "username_code", unique = true)
    private String usernameCode;
    @Column(length = 1000)
    @JsonIgnore
    private String token;
    @Column(length = 1000)
    @JsonIgnore
    private String mobileToken;
    @Column(name = "check_code", length = 6)
    private String checkCode;
    @Column(name = "code_requested_times", columnDefinition = "integer default 0")
    private int codeRequestedTimes;
    @Column(name = "expiration_code_date")
    private LocalDateTime expirationCodeDate;
    @Column(name = "request_attemps", columnDefinition = "integer default 0")
    private int requestAttemps;

    @Column(name = "password_attempts", columnDefinition = "integer default 0")
    private int passwordAttempts;


}