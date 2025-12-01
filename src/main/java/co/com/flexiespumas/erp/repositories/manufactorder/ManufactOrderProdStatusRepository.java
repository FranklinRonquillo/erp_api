package co.com.flexiespumas.erp.repositories.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProdStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ManufactOrderProdStatusRepository extends JpaRepository<ManufactOrderProdStatus, Long> {


    List<ManufactOrderProdStatus> findAllByIsActiveTrue();

    Optional<ManufactOrderProdStatus> findByIdAndIsActiveTrue(Long manufactOrderProdStatusId);

    Optional<ManufactOrderProdStatus> findByNameEqualsIgnoreCase(String name);

    @Query(value = "SELECT mps.* FROM manufacture_order_product_status mps INNER JOIN manufacture_order_products mp ON mps.id = mp.manufacture_order_product_status_id WHERE mps.id=:manufactOrderProdStatusId", nativeQuery = true)
    Optional<ManufactOrderProdStatus> verifyUsingManufactOrderProdStatus(Long manufactOrderProdStatusId);
}
