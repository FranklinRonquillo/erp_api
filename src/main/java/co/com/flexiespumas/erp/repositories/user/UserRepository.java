package co.com.flexiespumas.erp.repositories.user;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.objects.utils.AuthorizationObject;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByEmailIgnoreCaseOrUsernameCode(String email, String usernameCode);

    Optional<Users> findByEmailIgnoreCase(String email);

    @Query(value = "SELECT p.full_name FROM profiles p " +
                   "INNER JOIN users u ON u.id = p.user_id " +
                   "WHERE u.id = :userId " +
                   "ORDER BY p.id ASC limit 1", nativeQuery = true)
    String findFullNameProfileByUserId(Long userId);

    @Query(value = "SELECT r.id FROM roles r " +
                   "INNER JOIN profile_access pa ON r.id = pa.role_id " +
                   "INNER JOIN profiles p ON p.id = pa.profile_id " +
                   "INNER JOIN users u ON u.id = p.user_id " +
                   "WHERE u.id = :userId " +
                   "ORDER BY p.id ASC limit 1", nativeQuery = true)
    Long findRoleIdByUserId(Long userId);

    @Query(value = "SELECT p.phone_number FROM users u " +
                   "INNER JOIN profiles p ON u.id = p.user_id " +
                   "WHERE u.id = :userId " +
                   "ORDER BY p.id ASC limit 1", nativeQuery = true)
    String findPhoneNumberByUserId(Long userId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE users " +
                   "SET check_code = NULL, code_requested_times = 0, " +
                   "expiration_code_date = NULL, request_attemps = 0 " +
                   "WHERE id = :userId", nativeQuery = true)
    void clearPasswordRequestAttemptsValidByUserId(Long userId);

    @Query(value = "SELECT EXISTS(SELECT u.id FROM Users u " +
                   "INNER JOIN Profile p ON u = p.user  " +
                   "WHERE p.mobileAccess = true " +
                   "AND u = :user)")
    boolean validMobileAccess(Users user);

    @Query(value = "SELECT DISTINCT p FROM Profile p " +
                   "INNER JOIN Users u ON u = p.user " +
                   "WHERE u = :user " +
                   "ORDER BY p.id ASC limit 1")
    Profile findProfileIdByUserId(Users user);

    @Query(value = "SELECT EXISTS(SELECT DISTINCT u.id FROM users u " +
                   "INNER JOIN profiles p ON u.id = p.user_id " +
                   "WHERE (:userId IS NULL OR u.id = :userId) " +
                   "AND (UPPER(UNACCENT(u.email)) = UPPER(UNACCENT(:email)))) ", nativeQuery = true)
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long userId);

    @Query(value = "SELECT EXISTS(SELECT DISTINCT u.id FROM users u " +
                   "LEFT JOIN profiles p ON u.id = p.user_id " +
                   "WHERE (UPPER(UNACCENT(u.email)) = UPPER(UNACCENT(:email))) " +
                   "AND p.id != :profileId) ", nativeQuery = true)
    boolean validExistEmail(Long profileId, String email);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = """
            UPDATE users
            SET
                token = CASE WHEN :mobileAccess = false THEN :token ELSE token END,
                mobile_token = CASE WHEN :mobileAccess = true THEN :token ELSE mobile_token END
            WHERE id = :userId
            """, nativeQuery = true)
    void updateTokenForSession(Long userId, String token, boolean mobileAccess);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE users SET user_status_id = :userStatusId WHERE id = :userId", nativeQuery = true)
    void updateStatusForValidUser(Long userId, Long userStatusId);
    
    @Query(value = """
        SELECT DISTINCT p 
        FROM Profile p 
        INNER JOIN Users u ON u = p.user 
        WHERE 
            u.usernameCode = :usernameCode 
        ORDER BY p.id ASC limit 1 
        """)
    Profile findProfileIdByUsernameCode(String usernameCode);

    @Query(value = """
        SELECT p.authorizationObject
        FROM Profile p
        INNER JOIN Users u ON u = p.user
        WHERE
            u = :user
        ORDER BY p.id ASC limit 1
        """)
    Optional<AuthorizationObject> findAuthObjectProfileByUserId(Users user);
}
