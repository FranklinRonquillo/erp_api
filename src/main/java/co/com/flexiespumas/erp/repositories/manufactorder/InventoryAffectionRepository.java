package co.com.flexiespumas.erp.repositories.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.InventoryAffection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryAffectionRepository extends JpaRepository<InventoryAffection, Long> {
    List<InventoryAffection> findAllByIsActiveTrue();

    Optional<InventoryAffection> findByIdAndIsActiveTrue(Long inventoryAffectionId);

    Optional<InventoryAffection> findByNameEqualsIgnoreCase(String name);

    @Query(value = "SELECT ia.* FROM inventory_affections ia INNER JOIN manufacture_orders mo ON ia.id = mo.inventory_affection_id WHERE ia.id=:inventoryAffectionId", nativeQuery = true)
    Optional<InventoryAffection> verifyUsingInventoryAffection(Long inventoryAffectionId);
}
