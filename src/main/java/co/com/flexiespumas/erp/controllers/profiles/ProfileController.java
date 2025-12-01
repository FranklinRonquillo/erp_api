package co.com.flexiespumas.erp.controllers.profiles;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.ModuleVerify;
import co.com.flexiespumas.erp.enums.utils.ModulesEnum;
import co.com.flexiespumas.erp.objects.profiles.FilterProfile;
import co.com.flexiespumas.erp.objects.profiles.ProfAuthObj;
import co.com.flexiespumas.erp.request.profiles.LogoutProfRequest;
import co.com.flexiespumas.erp.request.profiles.ProfileRequest;
import co.com.flexiespumas.erp.request.profiles.UpdProfileRequest;
import co.com.flexiespumas.erp.request.profiles.UpdstatusRequest;
import co.com.flexiespumas.erp.request.profiles.UsernameCodeRequest;
import co.com.flexiespumas.erp.request.utils.FileRequest;
import co.com.flexiespumas.erp.request.utils.FilterRequest;
import co.com.flexiespumas.erp.responses.integrations.ProfilesRespNotiResponse;
import co.com.flexiespumas.erp.responses.profiles.ProfileResponse;
import co.com.flexiespumas.erp.responses.profiles.UsernameCodeResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.responses.utils.SuccessResponse;
import co.com.flexiespumas.erp.services.profiles.ProfileService;

import java.util.List;

@RestController
@RequestMapping("/profiles")
@ModuleVerify(enumValue = ModulesEnum.USERS)
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    // ----------METODOS GET----------

    @GetMapping(value = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Page<ProfileResponse>> findAllProfiles(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size,
            @RequestParam(name = "column", required = false) String column,
            @RequestParam(name = "order", required = false) String order,
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "statusId", required = false) List<Long> statusId) {
        return new DefaultResponse<>(
                profileService.findAllProfilesWithPagination(new FilterRequest(page, size, column, order),
                        new FilterProfile(search, statusId)));
    }

    @GetMapping(value = "/estandarization-id", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Page<ProfilesRespNotiResponse>> findAllProfilesForEzId(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size,
            @RequestParam(name = "column", required = false) String column,
            @RequestParam(name = "order", required = false) String order,
            @RequestParam(name = "search", required = false) String search) {

        return new DefaultResponse<>(
                this.profileService.findAllProfilesForEzIdWithPagination(
                        new FilterRequest(page, size, column, order),
                        new FilterProfile(search, null)));
    }

    @GetMapping(value = "/{profileId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.OK)
    public DefaultResponse<ProfileResponse> findProfileByProfileId(@PathVariable Long profileId) {
        return new DefaultResponse<>(this.profileService.findProfileResponseById(profileId));
    }

    @GetMapping(value = "/{profileId}/valid-exists-email", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SuccessResponse> validExistsEmail(@PathVariable Long profileId,
            @RequestParam(name = "email") String email) {
        return new DefaultResponse<>(profileService.validExistsEmail(profileId, email));
    }

    @GetMapping(path = "/{profileId}/auth-object", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProfAuthObj> findAuthObjectByProfileId(@PathVariable Long profileId) {
        return new DefaultResponse<>(profileService.findAuthObjectByProfileId(profileId));
    }

    // ----------METODOS POST----------

    @PostMapping(value = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.CREATED)
    public DefaultResponse<ProfileResponse> createProfile(@Valid @RequestBody ProfileRequest profileRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(profileService.createProfile(request, profileRequest));
    }

    @Hidden
    @PostMapping(value = "/send-emails", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.OK)
    public DefaultResponse<UsernameCodeResponse> updProfileSendEmailByUsernameCodes(
            @Valid @RequestBody UsernameCodeRequest usernameCodeReq) {
        return new DefaultResponse<>(profileService.updProfileSendEmailByUsernameCodes(usernameCodeReq));
    }

    // ----------METODOS PUT----------

    @PutMapping(value = "/{profileId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.OK)
    public DefaultResponse<ProfileResponse> updateProfileByProfileId(@PathVariable Long profileId,
            @Valid @RequestBody UpdProfileRequest profileRequest,
            HttpServletRequest tokenRequest) {
        return new DefaultResponse<>(profileService.updateProfileByProfileId(profileId, profileRequest, tokenRequest));
    }

    // ----------METODOS PATCH----------

    @PatchMapping(value = "/{profileId}/status", produces = { MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.OK)
    public DefaultResponse<ProfileResponse> updateProfileStatus(@PathVariable Long profileId,
            @Valid @RequestBody UpdstatusRequest updstatusRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(profileService.updateProfileStatus(request, profileId, updstatusRequest));
    }

    @PatchMapping(value = "/logouts", produces = { MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.OK)
    public DefaultResponse<SuccessResponse> logoutProfiles(@Valid @RequestBody LogoutProfRequest logoutProfRequest) {
        return new DefaultResponse<>(profileService.logoutProfiles(logoutProfRequest));
    }

    @PatchMapping(value = "/{profileId}/image", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.OK)
    public DefaultResponse<SuccessResponse> updateByProfileImageId(@PathVariable Long profileId,
            @RequestBody @Valid FileRequest fileRequest) {
        return new DefaultResponse<>(this.profileService.updateByProfileImageId(profileId, fileRequest));
    }

    // ----------METODOS DELETE----------

    // @DeleteMapping(value = "/{profileId}", produces =
    // {MediaType.APPLICATION_JSON_VALUE})
    // @ResponseStatus(HttpStatus.OK)
    // public DefaultResponse<SuccessResponse> deleteProfDirectoryById(@PathVariable
    // Long profileId,
    // HttpServletRequest request) {
    // return new
    // DefaultResponse<>(this.profileService.deleteProfDirectoryById(profileId,
    // profDirectoryId,
    // (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue())));
    // }

}