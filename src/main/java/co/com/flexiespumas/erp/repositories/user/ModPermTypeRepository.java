package co.com.flexiespumas.erp.repositories.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.user.ModPermType;

import java.util.Optional;

@Repository
public interface ModPermTypeRepository extends JpaRepository<ModPermType, Long> {

    @Query(value = "SELECT mdp.* from module_permission_types mdp " +
            "INNER JOIN permission_types pt ON mdp.permission_type_id = pt.id " +
            "WHERE mdp.module_id = :moduleId " +
            "AND UPPER(UNACCENT(pt.name)) =  UPPER(UNACCENT(:permissionTypeName))", nativeQuery = true)
    Optional<ModPermType> findModuleAndPermissionTypeNameWithUnaccent(Long moduleId, String permissionTypeName);
}
