package co.com.flexiespumas.erp.services.profiles;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.profiles.ProfileStatus;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.profiles.ProfileStatusRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.SuccessResponse;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfileStatusService {

    /*
     * Repositories
     * */
    private final ProfileStatusRepository profileStatusRepository;

    public List<ProfileStatus> findAllProfileStatus() {
        return profileStatusRepository.findAll();
    }

    public ProfileStatus findProfileStatusById(Long profileStatusId) {
        return this.checkOptionalEmpty(profileStatusRepository.findById(profileStatusId));
    }

    @Transactional
    public ProfileStatus createProfileStatus(NameRequest nameRequest) {
        Optional<ProfileStatus> optional = profileStatusRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        this.checkOptionalNotEmpty(optional);
        ProfileStatus profileStatus = new ProfileStatus();
        profileStatus.setName(nameRequest.getName());
        profileStatusRepository.save(profileStatus);
        return profileStatus;
    }

    @Transactional
    public ProfileStatus updateProfileStatus(NameRequest updateNameRequest, Long profileStatusId) {
        ProfileStatus profileStatus = this.findProfileStatusById(profileStatusId);
        if (!profileStatus.getName().equals(updateNameRequest.getName())) {
            Optional<ProfileStatus> optional = profileStatusRepository.findByNameEqualsIgnoreCase(updateNameRequest.getName());
            this.checkOptionalNotEmpty(optional);
            profileStatus.setName(updateNameRequest.getName());
            profileStatusRepository.save(profileStatus);
        }
        return profileStatus;
    }

    public ProfileStatus checkOptionalEmpty(Optional<ProfileStatus> optional) {
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.C01USER01);
        }
        return optional.get();
    }

    public void checkOptionalNotEmpty(Optional<ProfileStatus> optional) {
        if (optional.isPresent()) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER11);
        }
    }

    @Transactional
    public SuccessResponse deleteProfileStatusById(Long profileStatusId) {
        ProfileStatus profileStatus = this.findProfileStatusById(profileStatusId);
        if (profileStatusRepository.checkUsedProfileStatus(profileStatus)) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER12);
        }
        profileStatusRepository.deleteProfileStatus(profileStatus);
        return new SuccessResponse(true);
    }
}
