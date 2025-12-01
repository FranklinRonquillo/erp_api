package co.com.flexiespumas.erp.entities.user;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "permission_groups")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PermissionGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String label;

    @OneToMany(mappedBy = "permissionGroup", fetch = FetchType.LAZY)
    private Set<ModPermType> modPermTypes;
}