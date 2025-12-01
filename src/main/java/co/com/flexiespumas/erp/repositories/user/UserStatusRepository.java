package co.com.flexiespumas.erp.repositories.user;

import co.com.flexiespumas.erp.entities.user.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserStatusRepository extends JpaRepository<UserStatus, Long> {
    Optional<UserStatus> findByNameEqualsIgnoreCase(String name);

    List<UserStatus> findAllByIdIsNot(Long id);
}
