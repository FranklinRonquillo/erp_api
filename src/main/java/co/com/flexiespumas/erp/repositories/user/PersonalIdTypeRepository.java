package co.com.flexiespumas.erp.repositories.user;

import co.com.flexiespumas.erp.entities.user.PersonalIdType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonalIdTypeRepository extends JpaRepository<PersonalIdType, Long> {
    Optional<PersonalIdType> findByNameEqualsIgnoreCase(String name);
}
