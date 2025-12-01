package co.com.flexiespumas.erp.repositories.transaction;

import co.com.flexiespumas.erp.entities.transaction.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionTypeRepository extends JpaRepository<TransactionType, Long> {
    Optional<TransactionType> findByNameEqualsIgnoreCase(String name);

    @Query(value = "SELECT tt.* FROM transaction_type tt INNER JOIN transactions t ON" +
            " tt.id = t.transaction_type_id WHERE tt.id=:transactionTypeId", nativeQuery = true)
    Optional<TransactionType> verifyUsingTransactionType(Long transactionTypeId);
}
