package co.com.flexiespumas.erp.controllers.access;

import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.request.auths.LoginRequest;
import co.com.flexiespumas.erp.request.auths.LogoutRequest;
import co.com.flexiespumas.erp.responses.auths.LoginResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.access.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("")
@PublicIngress
@RequiredArgsConstructor
public class LoginController {

    /*
     * Services
     */
    private final LoginService loginService;

    /* Metodo utilizado para el inicio de la sesion de usuario */
    @PostMapping(path = "/login", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        return new DefaultResponse<>(loginService.login(loginRequest));
    }

    /*
     * Metodo utilizado para realizar el cierre de sesion limpiando el token activo
     * de la sesion
     */
    @PostMapping(path = "/logout", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<String> closeSession(@Valid @RequestBody LogoutRequest logoutRequest,
            HttpServletRequest tokenRequest) {
        return new DefaultResponse<>(loginService.closeSession(logoutRequest, tokenRequest));
    }

}
