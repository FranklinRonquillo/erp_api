package co.com.flexiespumas.erp.repositories.masterusers;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;

@Repository
public interface MasterUserTypeRepository extends JpaRepository<MasterUserType, Long> {
}
