package co.com.flexiespumas.erp.controllers.access;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.request.auths.ExtLoginRequest;
import co.com.flexiespumas.erp.responses.auths.ExtLoginResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.access.ExternalLoginService;

@RestController
@RequestMapping("")
@PublicIngress
@RequiredArgsConstructor
public class ExternalLoginController {

    /*
     * Services
     */
    private final ExternalLoginService extLoginService;

    /* Metodo utilizado para el inicio de la sesion de usuario */
    @PostMapping(path = "/external-login", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ExtLoginResponse> externalLogin(@Valid @RequestBody ExtLoginRequest extLoginRequest) {
        return new DefaultResponse<>(extLoginService.externalLogin(extLoginRequest));
    }

    /*
     * Metodo utilizado para realizar el cierre de sesion limpiando el token activo
     * de la sesion
     */
    @PostMapping(path = "/external-logout", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<String> closeSession(HttpServletRequest tokenRequest) {
        return new DefaultResponse<>(extLoginService.externalCloseSession(tokenRequest));
    }

}
