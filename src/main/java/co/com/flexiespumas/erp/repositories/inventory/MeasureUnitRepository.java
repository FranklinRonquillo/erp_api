package co.com.flexiespumas.erp.repositories.inventory;

import co.com.flexiespumas.erp.entities.product.MeasureUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MeasureUnitRepository extends JpaRepository<MeasureUnit, Long> {
    Optional<MeasureUnit> findByNameEqualsIgnoreCase(String name);

    List<MeasureUnit> findAllByIsActiveTrue();

    @Query(value = "SELECT m.* FROM measurement_units m INNER JOIN products p ON m.id = p.measurement_unit_id WHERE m.id=:measureUnitId", nativeQuery = true)
    Optional<MeasureUnit> verifyUsingMeasureUnit(Long measureUnitId);

    Optional<MeasureUnit> findByIdAndIsActiveTrue(Long id);
}
