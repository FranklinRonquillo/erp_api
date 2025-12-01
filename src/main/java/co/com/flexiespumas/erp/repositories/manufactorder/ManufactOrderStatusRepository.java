package co.com.flexiespumas.erp.repositories.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ManufactOrderStatusRepository extends JpaRepository<ManufactOrderStatus, Long> {
    List<ManufactOrderStatus> findAllByIsActiveTrue();

    Optional<ManufactOrderStatus> findByIdAndIsActiveTrue(Long manufactOrderStatusId);

    Optional<ManufactOrderStatus> findByNameEqualsIgnoreCase(String name);

    @Query(value = "SELECT mos.* FROM manufacture_order_status mos INNER JOIN manufacture_orders mo ON mos.id = mo.manufacture_order_status_id WHERE mos.id=:manufactOrderStatusId", nativeQuery = true)
    Optional<ManufactOrderStatus> verifyUsingManufactOrderStatus(Long manufactOrderStatusId);
}
