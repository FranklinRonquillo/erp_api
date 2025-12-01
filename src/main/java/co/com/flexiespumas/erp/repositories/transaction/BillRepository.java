package co.com.flexiespumas.erp.repositories.transaction;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.transaction.Bill;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {


}
