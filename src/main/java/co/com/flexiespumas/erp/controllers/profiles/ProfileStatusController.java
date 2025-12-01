package co.com.flexiespumas.erp.controllers.profiles;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.ModuleVerify;
import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.entities.profiles.ProfileStatus;
import co.com.flexiespumas.erp.enums.utils.ModulesEnum;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.responses.utils.SuccessResponse;
import co.com.flexiespumas.erp.services.profiles.ProfileStatusService;

import java.util.List;

@RestController
@RequestMapping("/profile-status")
@PublicIngress
@RequiredArgsConstructor
@Hidden
public class ProfileStatusController {

    /**
     * Services
     */
    private final ProfileStatusService profileStatusService;

    // ----------METODOS GET----------

    @GetMapping(value = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ProfileStatus>> findAllProfileStatus() {
        return new DefaultResponse<>(profileStatusService.findAllProfileStatus());
    }

    @GetMapping(value = "/{profileStatusId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProfileStatus> findProfileStatusById(@PathVariable Long profileStatusId) {
        return new DefaultResponse<>(profileStatusService.findProfileStatusById(profileStatusId));
    }

    // ----------METODOS POST----------

    @PostMapping(value = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @ModuleVerify(enumValue = ModulesEnum.USERS)
    public DefaultResponse<ProfileStatus> createProfileStatus(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(profileStatusService.createProfileStatus(nameRequest));
    }

    // ----------METODOS PUT----------

    @PutMapping(value = "/{profileStatusId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @ModuleVerify(enumValue = ModulesEnum.USERS)
    public DefaultResponse<ProfileStatus> updateProfileStatus(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long profileStatusId) {
        return new DefaultResponse<>(profileStatusService.updateProfileStatus(updateNameRequest, profileStatusId));
    }

    // ----------METODOS DELETE----------

    @DeleteMapping(value = "/{profileStatusId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SuccessResponse> deleteProfileStatusById(@PathVariable Long profileStatusId) {
        return new DefaultResponse<>(profileStatusService.deleteProfileStatusById(profileStatusId));
    }

}
