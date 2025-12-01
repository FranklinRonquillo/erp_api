package co.com.flexiespumas.erp.repositories.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderScheduleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ManufactOrderScheduleTypeRepository extends JpaRepository<ManufactOrderScheduleType, Long> {
    List<ManufactOrderScheduleType> findAllByIsActiveTrue();

    Optional<ManufactOrderScheduleType> findByIdAndIsActiveTrue(Long scheduleTypeId);

    Optional<ManufactOrderScheduleType> findByNameEqualsIgnoreCase(String name);

    @Query(value = "SELECT sct.* FROM manufacture_order_schedule_types sct INNER JOIN manufacture_order_schedules sc ON sct.id = sc.manufacture_order_schedule_type_id WHERE sct.id=:scheduleTypeId", nativeQuery = true)
    Optional<ManufactOrderScheduleType> verifyUsingManufactOrderScheduleType(Long scheduleTypeId);
}
