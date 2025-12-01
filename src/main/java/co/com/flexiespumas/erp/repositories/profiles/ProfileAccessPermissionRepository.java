package co.com.flexiespumas.erp.repositories.profiles;


import org.springframework.data.jpa.repository.JpaRepository;

import co.com.flexiespumas.erp.entities.profiles.ProfileAccessPermissions;

public interface ProfileAccessPermissionRepository extends JpaRepository<ProfileAccessPermissions, Long> {
}
