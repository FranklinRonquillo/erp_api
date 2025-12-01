package co.com.flexiespumas.erp.repositories.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ManufactOrderScheduleRepository extends JpaRepository<ManufactOrderSchedule, Long> {
}
