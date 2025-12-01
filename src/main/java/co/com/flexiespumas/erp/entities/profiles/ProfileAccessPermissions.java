package co.com.flexiespumas.erp.entities.profiles;

import co.com.flexiespumas.erp.entities.user.Permission;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "profile_access_permissions", indexes = {
                @Index(name = "idx_profile_access_permissions_profile_access_id", columnList = "profile_access_id"),
                @Index(name = "idx_profile_access_permissions_permission_id", columnList = "permission_id")
})
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ProfileAccessPermissions {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = ProfileAccess.class)
        @JoinColumn(name = "profile_access_id", nullable = false)
        private ProfileAccess profileAccess;
        @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Permission.class)
        @JoinColumn(name = "permission_id", nullable = false)
        private Permission permission;
}
