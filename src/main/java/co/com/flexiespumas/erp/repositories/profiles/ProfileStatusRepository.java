package co.com.flexiespumas.erp.repositories.profiles;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.profiles.ProfileStatus;

import java.util.Optional;

@Repository
public interface ProfileStatusRepository extends JpaRepository<ProfileStatus, Long> {

    Optional<ProfileStatus> findByNameEqualsIgnoreCase(String name);

    @Query(value = "SELECT EXISTS(SELECT DISTINCT ps.id FROM ProfileStatus ps " +
            "INNER JOIN Profile p on ps = p.profileStatus " +
            "WHERE ps = :profileStatus)")
    boolean checkUsedProfileStatus(ProfileStatus profileStatus);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "DELETE FROM ProfileStatus ps " +
            "WHERE ps =:profileStatus")
    void deleteProfileStatus(ProfileStatus profileStatus);


}
