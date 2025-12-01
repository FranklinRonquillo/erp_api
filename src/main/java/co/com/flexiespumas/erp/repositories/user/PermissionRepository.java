package co.com.flexiespumas.erp.repositories.user;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.user.Permission;
import co.com.flexiespumas.erp.entities.user.PermissionType;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.entities.user.Module;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.projections.users.ModPermTypeProjection;
import co.com.flexiespumas.erp.responses.users.ModPermTypeResponse;

import java.util.List;
import java.util.Optional;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {

    @Query(value = "SELECT p.* FROM permissions as p " +
            "INNER JOIN roles as r ON r.id = p.role_id " +
            "INNER JOIN profile_access as pa ON pa.role_id = r.id " +
            "INNER JOIN profiles as pr ON pr.id = pa.profile_id " +
            "INNER JOIN users u ON pr.user_id = u.id " +
            "where u.email=:email", nativeQuery = true)
    List<Permission> findPermissionsByUser(String email);

    @Query(value = "SELECT p FROM Permission p " +
            "INNER JOIN Role r ON r = p.role " +
            "INNER JOIN ProfileAccess pa ON pa.role = r " +
            "INNER JOIN Profile pr ON pr = pa.profile " +
            "where pr = :profile ")
    List<Permission> findPermissionsByUser(Profile profile);

    List<Permission> findPermissionsByRole(Role role);

    @Query(value = "SELECT DISTINCT p FROM Permission p " +
            "where p.role = :role OR  p IN (" +
            "SELECT DISTINCT pap.permission FROM ProfileAccessPermissions pap " +
            "INNER JOIN ProfileAccess pa ON pap.profileAccess = pa " +
            "WHERE pa.profile = :profile ) ")
    List<Permission> findPermissionsByRoleAndProfile(Role role, Profile profile);

    @Transactional
    @Modifying
    @Query(value = "DELETE FROM permissions " +
            "WHERE role_id=:roleId", nativeQuery = true)
    void cleanRolePermissions(Long roleId);

    Optional<Permission> findPermissionByRoleAndModPermType_ModuleAndModPermType_PermissionType(Role role,
            Module dependant, PermissionType permissionType);

    @Query(value = "SELECT DISTINCT new co.com.flexiespumas.erp.responses.users.ModPermTypeResponse(m.id, m.name, " +
            " (SELECT STRING_AGG(pt2.name, ',') FROM PermissionType pt2 WHERE pt2 IN " +
            " (SELECT DISTINCT pt3 FROM PermissionType pt3 " +
            "INNER JOIN ModPermType mpt2 ON pt3 = mpt2.permissionType " +
            "INNER JOIN Permission p2 ON mpt2 = p2.modPermType " +
            "WHERE mpt2.module = m AND p2.role = r))" +
            ")" +
            "FROM Users u " +
            "INNER JOIN Profile p ON u = p.user " +
            "INNER JOIN ProfileAccess pa ON p = pa.profile " +
            "INNER JOIN Role r ON pa.role = r " +
            "INNER JOIN Permission pe ON pe.role = r " +
            "INNER JOIN ModPermType mpt ON pe.modPermType = mpt " +
            "INNER JOIN Module m ON mpt.module = m " +
            "WHERE u = :user")
    List<ModPermTypeResponse> findModPermTypeResponseByUser(Users user);

    @Query(value = """
            WITH cte_profiles AS (
                SELECT
                    p.id,
                    p.user_id
                FROM profiles p
                INNER JOIN "users" u
                    ON p.user_id = u.id
                WHERE u.id = :userId
            ),

            cte_master_users AS (
                SELECT
                    mu.id
                FROM master_users mu
                WHERE mu.id = :userId
            ),

            cte_prof_superadmin AS (
                SELECT
                    p.user_id
                FROM cte_profiles p
                INNER JOIN "users" u
                    ON p.user_id = u.id
                WHERE u.is_superadmin
            ),

            cte_master_user_superadmin AS (
                SELECT
                    mu.id
                FROM cte_master_users cte_mu
                INNER JOIN master_users mu
                    ON mu.id = cte_mu.id
                WHERE mu.is_superadmin
            ),

            cte_valid_access AS (
                SELECT
                    p.role_id,
                    p.permission_group_id AS permission
                FROM permissions p
            ),

            cte_profile_access AS (
                SELECT
                    cte_access.permission
                FROM cte_profiles p
                INNER JOIN profile_access pa
                    ON p.id = pa.profile_id
                INNER JOIN cte_valid_access cte_access
                    ON pa.role_id = cte_access.role_id
            ),

            cte_profile_before_access AS (
                SELECT
                    mpt.module_id as module_id
                FROM cte_profiles p
                INNER JOIN profile_access pa
                    ON p.id = pa.profile_id
                INNER JOIN permissions pe
                    ON pa.role_id = pe.role_id
                INNER JOIN module_permission_types mpt
                    ON pe.module_permission_type_id = mpt.id
            ),

            cte_master_user_access AS (
                SELECT
                    cte_access.permission
                FROM cte_master_users mu
                INNER JOIN master_user_access mua
                    ON mu.id = mua.master_user_id
                INNER JOIN cte_valid_access cte_access
                    ON mua.role_id = cte_access.role_id
            ),

            cte_all_permissions AS (

                -- permisos directos
                SELECT
                    m.id,
                    m.name,
                    pt2.name AS permission_type
                FROM modules m
                INNER JOIN module_permission_types mpt2
                    ON m.id = mpt2.module_id
                INNER JOIN permission_types pt2
                    ON pt2.id = mpt2.permission_type_id
                WHERE (
                    (
                        :userTypeId = 1 AND (
                            (:userId IN (SELECT cte_super.user_id FROM cte_prof_superadmin cte_super))
                            OR (mpt2.permission_group_id IN (
                                SELECT cte_modules.permission
                                FROM cte_profile_access cte_modules
                            )
                            )
                                or
                            (
                                m.id in (select cte_bef_acc.module_id from cte_profile_before_access cte_bef_acc)
                            )
                        )
                    )
                    OR
                    (
                        :userTypeId != 1 AND (
                            (:userId IN (SELECT cte_master_super.id FROM cte_master_user_superadmin cte_master_super))
                            OR mpt2.permission_group_id IN (
                                SELECT cte_master_modules.permission
                                FROM cte_master_user_access cte_master_modules
                            )
                        )
                    )
                )

                UNION ALL

                -- permisos de dependencias
                SELECT
                    d.id,
                    d.name,
                    pt3.name AS permission_type
                FROM modules m
                INNER JOIN module_permission_types mpt
                    ON m.id = mpt.module_id
                INNER JOIN module_dependencies md
                    ON md.dependant_id = m.id
                INNER JOIN modules d
                    ON d.id = md.dependency_id
                INNER JOIN permission_types pt3
                    ON pt3.id = md.permission_type_id
                WHERE (
                    (
                        :userTypeId = 1 AND (
                            (:userId IN (SELECT cte_super.user_id FROM cte_prof_superadmin cte_super))
                            OR mpt.permission_group_id IN (
                                SELECT cte_modules.permission
                                FROM cte_profile_access cte_modules
                            )
                        )
                    )
                    OR
                    (
                        :userTypeId != 1 AND (
                            (:userId IN (SELECT cte_master_super.id FROM cte_master_user_superadmin cte_master_super))
                            OR mpt.permission_group_id IN (
                                SELECT cte_master_modules.permission
                                FROM cte_master_user_access cte_master_modules
                            )
                        )
                    )
                )
            )

            SELECT
                ap.id AS id,
                ap.name AS name,
                STRING_AGG(DISTINCT ap.permission_type, ',') AS permissionTypes
            FROM cte_all_permissions ap
            GROUP BY ap.id, ap.name
            ORDER BY ap.id;
            """, nativeQuery = true)
    List<ModPermTypeProjection> findModPermTypeResponseByUserIdAndUserTypeId(Long userId, Long userTypeId);

    @Query(value = "SELECT p FROM Permission p " +
            "INNER JOIN Role r ON r = p.role " +
            "INNER JOIN MasterUserAccess mua ON mua.role = r " +
            "INNER JOIN MasterUser mu ON mu = mua.masterUser " +
            "where mu = :masterUser ")
    List<Permission> findPermissionsByMasterUser(MasterUser masterUser);
}
