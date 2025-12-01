package co.com.flexiespumas.erp.repositories.masterusers;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserAccess;

import java.util.Optional;

@Repository
public interface MasterUserAccessRepository extends JpaRepository<MasterUserAccess, Long> {

    Optional<MasterUserAccess> findByMasterUser(MasterUser masterUser);

    @Query(value = "SELECT EXISTS (SELECT 1 FROM MasterUserAccess mua " +
                   "INNER JOIN Role r ON mua.role = r " +
                   "WHERE mua.masterUser = :masterUser AND r.id = :roleId)")
    boolean validProfileAccess(MasterUser masterUser, Long roleId);
}
