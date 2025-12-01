package co.com.flexiespumas.erp.entities.user;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "module_dependencies",
        indexes = {
                @Index(name = "idx_module_dependencies_dependency_id", columnList = "dependency_id"),
                @Index(name = "idx_module_dependencies_dependant_id", columnList = "dependant_id")
        })
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ModuleDependency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(targetEntity = Module.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "dependency_id")
    private Module dependency;
    @ManyToOne(targetEntity = Module.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "dependant_id")
    private Module dependant;
    @ManyToOne(targetEntity = PermissionType.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "permission_type_id")
    private PermissionType permissionType;
}
