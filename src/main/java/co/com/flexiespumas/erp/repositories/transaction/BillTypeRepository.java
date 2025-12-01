package co.com.flexiespumas.erp.repositories.transaction;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.transaction.BillType;

@Repository
public interface BillTypeRepository extends JpaRepository<BillType, Long> {


}
