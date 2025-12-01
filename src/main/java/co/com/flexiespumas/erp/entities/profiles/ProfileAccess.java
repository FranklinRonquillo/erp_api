package co.com.flexiespumas.erp.entities.profiles;

import co.com.flexiespumas.erp.entities.audience.Audience;
import co.com.flexiespumas.erp.entities.user.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "profile_access",
        indexes = {
                @Index(name = "idx_profile_access_profile_id", columnList = "profile_id"),
                @Index(name = "idx_profile_access_role_id", columnList = "role_id")
        })

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ProfileAccess {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Profile.class)
    @JoinColumn(name = "profile_id", nullable = false)
    private Profile profile;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Role.class)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @ManyToOne(targetEntity = Audience.class)
    @JoinColumn(name = "audience_id")
    private Audience audience;

    public ProfileAccess(Profile profile, Role role, Audience audience) {
        this.profile = profile;
        this.role = role;
        this.audience = audience;
    }
}
