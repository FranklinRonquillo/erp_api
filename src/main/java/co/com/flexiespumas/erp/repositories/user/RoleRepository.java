package co.com.flexiespumas.erp.repositories.user;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.projections.users.RoleDashboardProjection;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    @Query(value = """
             SELECT EXISTS (
               SELECT 1 FROM roles
               WHERE UNACCENT(LOWER(name)) = UNACCENT(LOWER(:name))
             )
            """, nativeQuery = true)
    boolean existsByNameIgnoreCase(String name);

    @Query("""
            SELECT r FROM Role r
            JOIN r.roleStatus rs
            WHERE rs.id = 1
            AND  r.id NOT IN (1)
            AND r.masterUserType = :masterUserType
            ORDER BY r.name ASC
            """)
    List<Role> findAllByMasterUserTypeOrderByNameAsc(MasterUserType masterUserType);

    @Query("""
       SELECT r
       FROM Role r
       WHERE r.masterUserType.id = :masterUserTypeId
         AND r.individualAccess = :individualAccess
         AND r.isActive = true
       ORDER BY r.name ASC
       """)
    List<Role> findAllByMasterUserTypeIdAndIndividualAccessOrderByNameAsc(
            Long masterUserTypeId,
            boolean individualAccess);

    Optional<Role> findByIdAndRoleStatusId(Long roleId, Long statusId);

    @Query(value = "SELECT r.* FROM roles r INNER JOIN permissions p ON r.id = p.role_id " +
            "INNER JOIN profile_access pa ON r.id = pa.role_id WHERE r.id=:roleId", nativeQuery = true)
    Optional<Role> verifyUsingRole(Long roleId);

    Optional<Role> findByNameEqualsIgnoreCase(String name);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE users SET token = null WHERE id " +
            "IN (select u.id from roles r INNER JOIN profile_access pa " +
            "ON r.id = pa.role_id INNER JOIN profiles pr " +
            "ON pa.profile_id = pr.id INNER JOIN users u " +
            "ON pr.user_id = u.id " +
            "WHERE r.id = :roleId)", nativeQuery = true)
    void updateTokenRole(Long roleId);

    @Query(value = """
            SELECT r.*
              FROM ROLES r
              WHERE r.id != 11
              AND r.id IN
                  (SELECT p.role_id
                   FROM permissions p
                   WHERE p.module_permission_type_id IN
                       (SELECT mpt.id
                        FROM module_permission_types mpt
                        WHERE mpt.module_id IN (:modulesId)
                        AND (:#{#permissionTypeId == null or #permissionTypeId.isEmpty()} OR mpt.permission_type_id IN (:permissionTypeId))))""", nativeQuery = true)
    List<Role> findRolesByModulesIdsAndPermissionTypeIds(List<Long> modulesId, List<Long> permissionTypeId);

    @Query(value = """
             SELECT
               r.id AS id,
               r.name AS roleName,
               r.updated_at AS updatedAt,
               rs.id AS statusId,
               rs.name AS statusName,
               COALESCE(pa.usersCount, 0) AS usersCount,
               t.tagsJson,
               t.tagsConcat
            FROM roles r
            LEFT JOIN role_status rs ON rs.id = r.role_status_id
            LEFT JOIN (
               SELECT
                  rt.role_id,
                  COALESCE(
                      json_agg(
                         jsonb_build_object('id', t.id, 'name', t.name, 'color', t.color)
                      ), '[]'
                  ) AS tagsJson,
                  STRING_AGG(t.name, ', ' ORDER BY t.name) AS tagsConcat
               FROM role_tags rt
               JOIN tags t ON t.id = rt.tag_id
               GROUP BY rt.role_id
            ) t ON t.role_id = r.id
            LEFT JOIN (
               SELECT pa.role_id, COUNT(pa.profile_id) AS usersCount
               FROM profile_access pa
               GROUP BY pa.role_id
            ) pa ON pa.role_id = r.id
            where r.individual_access = :individualAccess
            """, countQuery = """
            SELECT COUNT(*) FROM roles
            """, nativeQuery = true)
    Page<RoleDashboardProjection> findDashboardRoles(Pageable pageable, boolean individualAccess);

    Optional<Role> findByIdAndDeletedAtIsNull(Long id);

    @Query("""
                SELECT DISTINCT r
                FROM Role r
                LEFT JOIN FETCH r.audiences a
                WHERE r.id = :id
                AND r.deletedAt IS NULL
            """)
    Optional<Role> findWithAudiencesByIdAndDeletedAtIsNull(Long id);
}