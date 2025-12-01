package co.com.flexiespumas.erp.repositories.transaction;

import co.com.flexiespumas.erp.entities.transaction.SellInvoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SellInvoiceRepository extends JpaRepository<SellInvoice, Long> {
    Optional<SellInvoice> findByCodeEqualsIgnoreCaseAndIsActiveTrue(String code);

    List<SellInvoice> findAllByIsActiveTrue();

    Optional<SellInvoice> findByIdAndIsActiveTrue(Long sellInvoiceId);

    @Query(value = "SELECT s.* FROM sell_invoices s INNER JOIN transactions t ON" +
            " s.id = t.sell_invoice_id WHERE s.id=:sellInvoiceId", nativeQuery = true)
    Optional<SellInvoice> verifyUsingSellInvoice(Long sellInvoiceId);
}
