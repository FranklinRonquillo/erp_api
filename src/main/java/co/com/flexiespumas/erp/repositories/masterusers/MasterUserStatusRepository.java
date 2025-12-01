package co.com.flexiespumas.erp.repositories.masterusers;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.masterusers.MasterUserStatus;

@Repository
public interface MasterUserStatusRepository extends JpaRepository<MasterUserStatus, Long> {
}
