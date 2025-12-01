package co.com.flexiespumas.erp.entities.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "module_permission_types",
        indexes = {
                @Index(name = "idx_module_permission_types_module_id", columnList = "module_id"),
                @Index(name = "idx_module_permission_types_permission_type_id", columnList = "permission_type_id")
        })
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ModPermType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id", nullable = false)
    private Module module;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "permission_type_id", nullable = false)
    private PermissionType permissionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "permission_group_id")
    private PermissionGroup permissionGroup;
}