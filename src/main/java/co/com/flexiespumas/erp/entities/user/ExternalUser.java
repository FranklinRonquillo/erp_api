package co.com.flexiespumas.erp.entities.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Entity
@Table(name = "external_users",
        indexes = {
                @Index(name = "idx_external_users_username", columnList = "username"),
                @Index(name = "idx_external_user_status_id", columnList = "user_status_id")
        })
@Getter
@Setter
@RequiredArgsConstructor
@EqualsAndHashCode
public class ExternalUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String password;
    private String name;
    @ManyToOne(targetEntity = UserStatus.class, optional = false)
    @JoinColumn(name = "user_status_id", nullable = false)
    private UserStatus userStatus;
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDate createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDate updatedAt;
    @Column(name = "username", unique = true)
    private String username;
    @Column(length = 1000)
    @JsonIgnore
    private String token;
}
