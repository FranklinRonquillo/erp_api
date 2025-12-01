package co.com.flexiespumas.erp.repositories.transaction;

import co.com.flexiespumas.erp.entities.transaction.PurchaseInvoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PurchaseInvoiceRepository extends JpaRepository<PurchaseInvoice, Long> {
    Optional<PurchaseInvoice> findByCodeEqualsIgnoreCaseAndIsActiveTrue(String code);

    List<PurchaseInvoice> findAllByIsActiveTrue();

    Optional<PurchaseInvoice> findByIdAndIsActiveTrue(Long purchaseInvoiceId);

    @Query(value = "SELECT p.* FROM purchase_invoices p INNER JOIN transactions t ON" +
            " p.id = t.purchase_invoice_id WHERE p.id=:purchaseInvoiceId", nativeQuery = true)
    Optional<PurchaseInvoice> verifyUsingPurchaseInvoice(Long purchaseInvoiceId);
}
