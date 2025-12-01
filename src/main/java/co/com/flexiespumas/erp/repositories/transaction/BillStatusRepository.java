package co.com.flexiespumas.erp.repositories.transaction;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.transaction.BillStatus;

@Repository
public interface BillStatusRepository  extends JpaRepository<BillStatus, Long> {


}
