package co.com.flexiespumas.erp.repositories.transaction;

import co.com.flexiespumas.erp.entities.transaction.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProviderRepository extends JpaRepository<Provider, Long> {
    Optional<Provider> findByNameEqualsIgnoreCaseAndIsActiveTrue(String name);

    List<Provider> findAllByIsActiveTrue();

    @Query(value = "SELECT p.* FROM providers p INNER JOIN transactions t " +
            "ON p.id = t.provider_id WHERE p.id=:providerId", nativeQuery = true)
    Optional<Provider> verifyUsingProvider(Long providerId);

    Optional<Provider> findByIdAndIsActiveTrue(Long providerId);
}
