package co.com.flexiespumas.erp.repositories.user;

import co.com.flexiespumas.erp.entities.user.PermissionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PermissionTypeRepository extends JpaRepository<PermissionType, Long> {
    Optional<PermissionType> findByNameEqualsIgnoreCase(String name);
}
