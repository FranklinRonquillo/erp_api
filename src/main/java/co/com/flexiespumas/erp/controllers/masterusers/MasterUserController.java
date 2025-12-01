package co.com.flexiespumas.erp.controllers.masterusers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.ModuleVerify;
import co.com.flexiespumas.erp.enums.utils.ModulesEnum;
import co.com.flexiespumas.erp.request.masterusers.AssignEmailsToProviderRequest;
import co.com.flexiespumas.erp.request.masterusers.CreateMasterUserRequest;
import co.com.flexiespumas.erp.request.masterusers.UpdMasterUserRequest;
import co.com.flexiespumas.erp.request.masterusers.UpdMasterUserStatusRequest;
import co.com.flexiespumas.erp.request.masterusers.UpdStatusRequest;
import co.com.flexiespumas.erp.responses.masterusers.MasterUserResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.masterusers.MasterUserService;

import java.util.List;

@RestController
@RequestMapping("/master-users")
@ModuleVerify(enumValue = ModulesEnum.USERS)
@RequiredArgsConstructor
public class MasterUserController {

    private final MasterUserService masterUserService;

    // ----------METODOS GET----------

    // ----------METODOS POST----------

    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<MasterUserResponse> createMasterUser(
            @Valid @RequestBody CreateMasterUserRequest masterUserRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(masterUserService.createMasterUser(request, masterUserRequest));
    }

    @PostMapping(path = "/assign-emails-provider", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<MasterUserResponse>> assignEmailsToProvider(
            @Valid @RequestBody AssignEmailsToProviderRequest assignEmailsToProviderRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(masterUserService.assignEmailsToProvider(assignEmailsToProviderRequest, request));
    }

    // ----------METODOS PUT----------

    @PutMapping(path = "/{masterUserId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<MasterUserResponse> updateMasterUser(@PathVariable Long masterUserId,
            @RequestParam Long masterUserTypeId,
            @Valid @RequestBody UpdMasterUserRequest updMasterUserRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(
                masterUserService.updateMasterUser(masterUserId, masterUserTypeId, updMasterUserRequest, request));
    }

    // ----------METODOS DELETE----------

    // ----------METODOS PATCH----------

    @PatchMapping(value = "/{masterUserId}/status", produces = { MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.OK)
    public DefaultResponse<MasterUserResponse> changeMasterUserStatus(@PathVariable Long masterUserId,
            @RequestParam Long masterUserTypeId,
            @Valid @RequestBody UpdStatusRequest updstatusRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(
                masterUserService.changeStatus(masterUserId, masterUserTypeId, updstatusRequest, request));
    }

    @PatchMapping(value = "/status", produces = { MediaType.APPLICATION_JSON_VALUE })
    @ResponseStatus(HttpStatus.OK)
    public void updateMasterUserStatus(@Valid @RequestBody UpdMasterUserStatusRequest updMasterUserStatusRequest,
            HttpServletRequest request) {
        masterUserService.updateMasterUserStatus(updMasterUserStatusRequest, request);
    }
}
