package co.com.flexiespumas.erp.entities.masterusers;

import co.com.flexiespumas.erp.entities.user.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "master_user_access",
        indexes = {
                @Index(name = "master_user_access_name_index", columnList = "name"),
                @Index(name = "master_user_access_keyword_index", columnList = "keyword")
        })

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class MasterUserAccess {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = MasterUser.class)
    @JoinColumn(name = "master_user_id", nullable = false)
    private MasterUser masterUser;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Role.class)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;
    private String name;
    private String description;
    @JoinColumn(name = "is_active")
    private boolean active;
    private String keyword;

    public MasterUserAccess(MasterUser masterUser, Role role) {
        this.masterUser = masterUser;
        this.role = role;
    }
}
