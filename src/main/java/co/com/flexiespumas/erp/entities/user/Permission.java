package co.com.flexiespumas.erp.entities.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "permissions",
        indexes = {
                @Index(name = "idx_permissions_role_id", columnList = "role_id"),
                @Index(name = "idx_permissions_module_permission_type_id", columnList = "module_permission_type_id")
        })
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @ManyToOne
    @JoinColumn(name = "permission_group_id")
    private PermissionGroup permissionGroup;

    //eliminar
    @ManyToOne
    @JoinColumn(name = "module_permission_type_id")
    private ModPermType modPermType;

    public Permission(Role role, PermissionGroup permissionGroup) {
        this.role = role;
        this.permissionGroup = permissionGroup;
    }
}
