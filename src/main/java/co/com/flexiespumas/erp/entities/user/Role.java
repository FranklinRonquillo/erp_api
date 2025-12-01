package co.com.flexiespumas.erp.entities.user;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.entities.audience.Audience;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;
import co.com.flexiespumas.erp.request.user.RoleRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "roles",
        indexes = {
                @Index(name = "idx_roles_name", columnList = "name"),
                @Index(name = "idx_roles_is_active", columnList = "is_active"),
                @Index(name = "idx_roles_master_user_type_id", columnList = "is_active")
        })
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private LocalDate deletedAt;
    private boolean isActive;
    @ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "createdBy"})
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Users createdBy;
    @ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "updatedBy"})
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Users updatedBy;
    @ManyToOne(cascade = CascadeType.ALL, targetEntity = MasterUserType.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "master_user_type_id")
    private MasterUserType masterUserType;
    @ManyToOne
    @JoinColumn
    private RoleStatus roleStatus;
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<RoleTag> roleTags;
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Permission> permissions;
    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private List<Audience> audiences;

    @Column(name = "individual_access", columnDefinition = "boolean default false")
    private boolean individualAccess;

    public Role(RoleRequest roleRequest, RoleStatus roleStatus, MasterUserType masterUserType, Users user) {
        this.name = roleRequest.name();
        this.description = roleRequest.description();
        this.roleStatus = roleStatus;
        this.masterUserType = masterUserType;
        this.createdAt = LocalDate.now();
        this.updatedAt = createdAt;
        this.createdBy = user;
    }
}
