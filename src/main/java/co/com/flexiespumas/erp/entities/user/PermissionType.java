package co.com.flexiespumas.erp.entities.user;

import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "permission_types",
        indexes = {
                @Index(name = "idx_permission_types_name", columnList = "name"),
                @Index(name = "idx_permission_types_master_user_type_id", columnList = "master_user_type_id")
        })
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PermissionType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
//    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = MasterUserType.class, fetch = FetchType.LAZY)
//    @JoinColumn(name = "master_user_type_id", nullable = false)
    @ManyToOne(cascade = CascadeType.ALL, targetEntity = MasterUserType.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "master_user_type_id")
    private MasterUserType masterUserType;
}
