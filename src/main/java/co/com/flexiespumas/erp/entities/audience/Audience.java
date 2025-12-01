package co.com.flexiespumas.erp.entities.audience;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import co.com.flexiespumas.erp.entities.user.Role;

import java.util.List;

@Entity
@Table(name = "audiences",
        indexes = {
                @Index(name = "idx_audiences_est_org_ids", columnList = "est_org_ids"),
                @Index(name = "idx_audiences_est_geo_ids", columnList = "est_geo_ids"),
                @Index(name = "idx_audiences_store_id", columnList = "store_id"),
                @Index(name = "idx_audiences_work_position_category_id", columnList = "work_position_category_id"),
                @Index(name = "idx_audiences_group_id", columnList = "group_id")
        })
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Audience {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(targetEntity = Role.class)
    @JoinColumn(name = "role_id")
    private Role role;

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb", name = "est_org_ids")
    private List<Long> estOrgIds;

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb", name = "est_geo_ids")
    private List<Long> estGeoIds;

    @Column(name = "store_id")
    private Long storeId;

    @Column(name = "work_position_category_id")
    private Long workPositionCategoryId;

    @Column(name = "group_id")
    private Long groupId;

    @Column(name = "is_approval_manager")
    private Boolean approvalManager;

    @Column(name = "profile_id")
    private Long profileId;
}
