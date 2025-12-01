package co.com.flexiespumas.erp.entities.profiles;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.objects.utils.AuthorizationObject;
import co.com.flexiespumas.erp.objects.utils.FileDocument;
import co.com.flexiespumas.erp.objects.utils.PhoneMask;
import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.*;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Table(name = "profiles",
        indexes = {
                @Index(name = "idx_profiles_user_id", columnList = "user_id"),
                @Index(name = "idx_profiles_profile_status_id", columnList = "profile_status_id"),
                @Index(name = "idx_profiles_hired_date", columnList = "hired_date"),
                @Index(name = "idx_profiles_approval_manager_profile_id", columnList = "approval_manager_profile_id"),
                @Index(name = "idx_profiles_work_position_id", columnList = "work_position_id"),
                @Index(name = "idx_profiles_work_position_category_id", columnList = "work_pos_category_id"),
                @Index(name = "idx_profiles_store_id", columnList = "store_id"),
                @Index(name = "idx_profiles_cost_center_id", columnList = "work_pos_cost_center_id"),
                @Index(name = "idx_profiles_work_position_geographic_structure", columnList = "geography_struct_ids"),
                @Index(name = "idx_profiles_work_position_organizational_structure", columnList = "organizative_struct_ids"),
        })
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(targetEntity = Users.class)
    @JoinColumn(name = "user_id")
    private Users user;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "maiden_name")
    private String maidenName;

    @Column(name = "full_name")
    private String fullName;

    @Type(JsonType.class)
    @Column(name = "image_file", columnDefinition = "jsonb")
    private FileDocument imageFile;

    @Type(JsonType.class)
    @Column(name = "authorization_object", columnDefinition = "jsonb")
    private AuthorizationObject authorizationObject;

    @ManyToOne(optional = false, targetEntity = ProfileStatus.class)
    @JoinColumn(name = "profile_status_id", nullable = false)
    private ProfileStatus profileStatus;

    @Column(name = "birthdate")
    private LocalDate birthdate;

    @Type(JsonType.class)
    @Column(name = "phone_number", columnDefinition = "jsonb")
    private PhoneMask phoneNumber;

    @Column(name = "mobile_access", columnDefinition = "boolean default false")
    private boolean mobileAccess;

    @Column(name = "hired_date")
    private LocalDate hiredDate;

    private String gender;

    @ManyToOne(targetEntity = Profile.class)
    @JoinColumn(name = "approval_manager_profile_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "approval_manager_profile_id"})
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Profile approvalManagerProfile;

    @ManyToOne(targetEntity = Profile.class)
    @JoinColumn(name = "human_capital_manager_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "human_capital_manager_id"})
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Profile humanCapitalManager;

    @Column(name = "work_position_id")
    private Long workPositionId;

    @Column(name = "work_position_code")
    private String workPositionCode;

    @Column(name = "work_position_denomination")
    private String workPositionDenomination;

    @Column(name = "work_center")
    private String workCenter;

    @Column(name = "work_pos_category_id")
    private Long workPositionCategoryId;

    @Column(name = "work_pos_category_code")
    private String workPositionCategoryCode;

    @Column(name = "work_pos_category_denomination")
    private String workPositionCategoryDenomination;

    @Column(name = "work_pos_approbal_manager_id")
    private Long workPosApprobalManagerId;

    @Column(name = "compensation_tab_id")
    private Long compTabId;

    @Column(name = "compensation_tab_code")
    private String compTabCode;

    @Column(name = "compensation_tab_denomination")
    private String compTabDenomination;

    @Column(name = "compensation_category_id")
    private Long compCategoryId;

    @Column(name = "compensation_category_code")
    private String compCategoryCode;

    @Column(name = "compensation_category_denomination")
    private String compCategoryDenomination;

    @Column(name = "geography_struct_ids")
    private String geographyStructIds;

    @Column(name = "geography_struct_names")
    private String geographyStructNames;

    @Column(name = "organizative_struct_ids")
    private String organizativeStructIds;

    @Column(name = "organizative_struct_names")
    private String organizativeStructNames;

    @Column(name = "work_pos_cost_center_id")
    private Long workPosCostCenterId;

    @Column(name = "work_pos_cost_center_code")
    private String workPosCostCenterCode;

    @Column(name = "work_pos_cost_center_denomination")
    private String workPosCostCenterDenomination;

    @Column(name = "store_id")
    private Long storeId;

    @Column(name = "store_code")
    private String storeCode;

    @Column(name = "store_denomination")
    private String storeDenomination;

    @Column(name = "store_cost_center_id")
    private Long storeCostCenterId;

    @Column(name = "store_cost_center_code")
    private String storeCostCenterCode;

    @Column(name = "store_cost_center_denomination")
    private String storeCostCenterDenomination;

    @Type(JsonType.class)
    @Column(name = "group_ids", columnDefinition = "jsonb")
    private List<Long> groupIds;

    @Type(JsonType.class)
    @Column(name = "field_values", columnDefinition = "jsonb")
    private Map<String, Object> fieldValues;

    @Column(columnDefinition = "bigint default 0")
    private Long terminations = 0L;

    @Column(name = "vendor_group_code")
    private String vendorGroupCode;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}