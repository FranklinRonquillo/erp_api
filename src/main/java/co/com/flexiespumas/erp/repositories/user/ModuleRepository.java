package co.com.flexiespumas.erp.repositories.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.projections.users.ModuleProjection;
import co.com.flexiespumas.erp.entities.user.Module;

import java.util.List;
import java.util.Optional;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {

    @Query(value = "SELECT m.* FROM modules m INNER JOIN module_permission_types p ON m.id = p.module_id WHERE m.id=:moduleId", nativeQuery = true)
    Optional<Module> verifyUsingModule(Long moduleId);

    List<Module> findAllByParentIsNullAndIsVisibleTrueAndIsActiveTrueOrderByPositionAsc();

    @Query(value = """
              WITH RECURSIVE cte_valid_modules AS (
                 SELECT DISTINCT
                     pg.id,
                     mpg.module_id,
                     pg.name,
                     pg.label
                 FROM permission_groups pg
                 JOIN module_permission_types mpg ON pg.id = mpg.permission_group_id
                 JOIN modules m ON m.id = mpg.module_id
                 WHERE m.is_active = true
             ),
             cte_mod_parents AS (
                 SELECT
                     m.*,
                     1 AS mod_level,
                     0::bigint AS mod_parent_id
                 FROM modules m
                 WHERE m.parent_id IS NULL
                   AND m.is_active = TRUE
                   AND m.is_visible = TRUE
                   AND m.id = :id
             ),
             cte_childs AS (
                 SELECT
                     m.*,
                     (cte_parent.mod_level + 1) AS mod_level,
                     cte_parent.id AS mod_parent_id
                 FROM modules m
                 JOIN cte_mod_parents cte_parent ON m.parent_id = cte_parent.id
                 WHERE m.is_active = TRUE
                   AND m.is_visible = TRUE
             ),
             cte_descendants AS (
                 SELECT id AS ancestor_id, id AS descendant_id
                 FROM modules

                 UNION ALL

                 SELECT cd.ancestor_id, m.id
                 FROM cte_descendants cd
                 JOIN modules m ON m.parent_id = cd.descendant_id
             )
             SELECT
                 cte_parent.id,
                 cte_parent.label,
                 (
                   SELECT COALESCE(
                     json_agg(
                       json_build_object(
                         'id', cte_child.id,
                         'label', cte_child.label,
                         'permissions',
                         COALESCE(
                           (
                             SELECT json_agg(
                               json_build_object('id', vm.id, 'label', vm.label)
                               ORDER BY vm.id
                             )
                             FROM (
                                SELECT DISTINCT vm.id, vm.label
                                FROM cte_valid_modules vm
                                JOIN cte_descendants d ON d.descendant_id = vm.module_id
                                WHERE d.ancestor_id = cte_child.id
                             ) vm -- hijo + sus descendientes
                           ),
                           '[]'::json
                         )
                       )
                       ORDER BY cte_child.position
                     ),
                     '[]'::json
                   )
                   FROM cte_childs cte_child
                   WHERE cte_child.mod_parent_id = cte_parent.id
                 ) AS submodules
             FROM cte_mod_parents cte_parent
             ORDER BY cte_parent.position
            """, nativeQuery = true)
    Optional<ModuleProjection> findWithSubmodulesAndPermissionsById(Long id);

    @Query(value = """
              WITH RECURSIVE cte_valid_groups AS (
                  SELECT DISTINCT
                      pg.id,
                      mpg.module_id,
                      pg."name",
                      pg.label
                  FROM permission_groups pg
                  JOIN module_permission_types mpg ON pg.id = mpg.permission_group_id
                  JOIN modules m ON m.id = mpg.module_id
                  JOIN permissions p ON p.permission_group_id = pg.id
                  WHERE m.is_active = true
                  AND p.role_id = :roleId
              ),
              cte_descendants AS (
                  SELECT id AS ancestor_id, id AS descendant_id
                  FROM modules

                  UNION ALL

                  SELECT cd.ancestor_id, m.id
                  FROM cte_descendants cd
                  JOIN modules m ON m.parent_id = cd.descendant_id
              ),
              -- Solo los modulos que tienen permisos con rol
              cte_modules_with_permissions AS (
                  SELECT DISTINCT d.ancestor_id AS module_id
                  FROM cte_valid_groups vg
                  JOIN cte_descendants d ON d.descendant_id = vg.module_id
              ),
              cte_mod_parents AS (
                  SELECT
                      m.*,
                      1 AS mod_level,
                      0::bigint AS mod_parent_id
                  FROM modules m
                  JOIN cte_modules_with_permissions mp ON m.id = mp.module_id
                  WHERE m.parent_id IS NULL
                  AND m.is_active = TRUE
                  AND m.is_visible = true
              ),
              cte_childs AS (
                  SELECT
                      m.*,
                      (cte_parent.mod_level + 1) AS mod_level,
                      cte_parent.id AS mod_parent_id
                  FROM modules m
                  JOIN cte_mod_parents cte_parent ON m.parent_id = cte_parent.id
                  JOIN cte_modules_with_permissions mp ON m.id = mp.module_id
                  WHERE m.is_active = TRUE
                  AND m.is_visible = TRUE
              )
              SELECT
                  cte_parent.id,
                  cte_parent.label,
                  (
                      SELECT COALESCE(
                          json_agg(
                              json_build_object(
                                  'id', cte_child.id,
                                  'label', cte_child.label,
                                  'permissions',
                                  COALESCE(
                                      (
                                          SELECT json_agg(
                                             json_build_object('id', vg.id, 'label', vg.label)
                                             ORDER BY vg.id
                                          )
                                          FROM (
                                              SELECT DISTINCT vg.id, vg.label
                                              FROM cte_valid_groups vg
                                              JOIN cte_descendants d ON d.descendant_id = vg.module_id
                                              WHERE d.ancestor_id = cte_child.id
                                          ) vg -- hijo + sus descendientes
                                      ),
                                      '[]'::json
                                  )
                              )
                              ORDER BY cte_child."position"
                          ),
                          '[]'::json
                      )
                      FROM cte_childs cte_child
                      WHERE cte_child.mod_parent_id = cte_parent.id
                  ) AS submodules
              FROM cte_mod_parents cte_parent
              ORDER BY cte_parent."position";
            """, nativeQuery = true)
    List<ModuleProjection> findWithSubmodulesAndPermissionsByRole(Long roleId);
}
