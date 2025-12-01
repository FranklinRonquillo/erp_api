package co.com.flexiespumas.erp.repositories.profiles;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.profiles.ProfileAccess;
import co.com.flexiespumas.erp.projections.roles.AudienceProjection;

import java.util.Optional;

public interface ProfileAccessRepository extends JpaRepository<ProfileAccess, Long> {
    Optional<ProfileAccess> findByProfileAndAudienceIsNull(Profile profile);

    @Query(value = "SELECT EXISTS (SELECT 1 FROM ProfileAccess pa " +
                   "INNER JOIN Role r ON pa.role = r " +
                   "WHERE pa.profile = :profile AND r.id = :roleId)")
    boolean validProfileAccess(Profile profile, Long roleId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = """
            UPDATE Users u
            SET u.isSuperadmin = true
            WHERE u = (SELECT p.user FROM Profile p WHERE p = :profile)
            """)
    void updateSuperAdmin(Profile profile);

    @Query(value = """
            SELECT p.id AS id,
                   u.username_code AS usernameCode,
                   p.full_name AS fullName,
                   p.work_pos_category_denomination AS work_position_category_denomination,
                   p.organizative_struct_names AS departmentName,
                   p.store_denomination AS storeDenomination
            FROM profile_access pa
            JOIN profiles p ON p.id = pa.profile_id
            JOIN users u ON u.id = p.user_id
            WHERE pa.audience_id = :audienceId""", nativeQuery = true)
    Page<AudienceProjection> findByAudience(Long audienceId, Pageable pageable);
}
