package co.com.flexiespumas.erp.controllers.access;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.request.auths.CreatePassRecoveryRequest;
import co.com.flexiespumas.erp.request.auths.ImeiRequest;
import co.com.flexiespumas.erp.request.auths.RefreshRequest;
import co.com.flexiespumas.erp.request.auths.UpdatePassRecoveryRequest;
import co.com.flexiespumas.erp.request.auths.UserRecoveryRequest;
import co.com.flexiespumas.erp.responses.auths.LoginResponse;
import co.com.flexiespumas.erp.responses.auths.SendMessageResponse;
import co.com.flexiespumas.erp.responses.auths.UpdatePassResponse;
import co.com.flexiespumas.erp.responses.users.ModPermTypeResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.responses.utils.ValidResponse;
import co.com.flexiespumas.erp.services.access.LoginService;

import java.util.List;

@RestController
@RequestMapping("/auth")
@PublicIngress
@RequiredArgsConstructor
public class AuthController {

    private final LoginService loginService;

    // Metodos PUT

    @PutMapping(path = "/refresh", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<LoginResponse> refreshToken(@Valid @RequestBody RefreshRequest refreshRequest,
            HttpServletRequest tokenRequest) {
        return new DefaultResponse<>(loginService.refreshToken(refreshRequest, tokenRequest));
    }

    /*
     * Metodo utilizado para obtener la informacion de los modulos y permisos que
     * tiene el usuario en el rol activo mediante el token
     */
    @GetMapping(path = "/permissions", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ModPermTypeResponse>> findModulesPermissions(HttpServletRequest tokenRequest) {
        return new DefaultResponse<>(loginService.findModulesPermissions(tokenRequest));
    }

    @PostMapping(path = "/user-recovery", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SendMessageResponse> userRecovery(@Valid @RequestBody UserRecoveryRequest recoveryRequest) {
        return new DefaultResponse<>(loginService.userRecovery(recoveryRequest));
    }

    @PostMapping(path = "/password-recovery", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SendMessageResponse> createPasswordRecovery(
            @Valid @RequestBody CreatePassRecoveryRequest recoveryRequest) {
        return new DefaultResponse<>(loginService.createPasswordRecovery(recoveryRequest));
    }

    @PostMapping(path = "/password-recovery/valid", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ValidResponse> validAccessCode(
            @Valid @RequestBody CreatePassRecoveryRequest recoveryRequest) {
        return new DefaultResponse<>(loginService.validAccessCode(recoveryRequest));
    }

    @PostMapping(path = "/password-recovery/cancel", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ValidResponse> cancelAccessCode(
            @Valid @RequestBody CreatePassRecoveryRequest recoveryRequest) {
        return new DefaultResponse<>(loginService.cancelAccessCode(recoveryRequest));
    }

    @PostMapping(path = "/enrollment/valid", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ValidResponse> enrollmentValidation(@Valid @RequestBody ImeiRequest recoveryRequest) {
        return new DefaultResponse<>(loginService.enrollmentValidation(recoveryRequest));
    }

    @PatchMapping(path = "/password-recovery", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<UpdatePassResponse> updatePasswordRecovery(
            @Valid @RequestBody UpdatePassRecoveryRequest updatePassRecoveryRequest) {
        return new DefaultResponse<>(loginService.updatePasswordRecovery(updatePassRecoveryRequest));
    }

}
