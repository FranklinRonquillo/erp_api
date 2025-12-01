package co.com.flexiespumas.erp.repositories.user;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.user.UserPhone;
import co.com.flexiespumas.erp.entities.user.Users;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserPhoneRepository extends JpaRepository<UserPhone, Long> {
    Optional<UserPhone> findByUserAndImei(Users user, String imei);

    List<UserPhone> findByImei(String imei);


    boolean existsByImei(String imei);

    Optional<UserPhone> findByImeiAndIsActiveTrue(String imei);

    boolean existsByUserAndImeiAndIsActiveTrue(Users user, String imei);

    boolean existsByImeiAndIsActiveTrue(String imei);

    boolean existsByImeiAndInactiveDateIsAfter(String imei, LocalDateTime minusMonths);

    int countByUser(Users user);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE UserPhone u " +
            "SET u.isActive = false, u.inactiveDate = :inactiveDate " +
            "WHERE u.user = :user")
    void inactiveUserPhonesUser(Users user, LocalDateTime inactiveDate);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = """
            UPDATE UserPhone u
            SET u.isActive = false, u.inactiveDate = :inactiveDate
            WHERE u.imei = :imei
            AND u.isActive = true
            """)
    void inactiveUserPhonesByImei(String imei, LocalDateTime inactiveDate);

}
