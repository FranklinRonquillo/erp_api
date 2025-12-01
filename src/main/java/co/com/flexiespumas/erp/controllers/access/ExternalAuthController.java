package co.com.flexiespumas.erp.controllers.access;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.request.auths.ExtRefreshRequest;
import co.com.flexiespumas.erp.responses.auths.ExtLoginResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.access.ExternalLoginService;

@RestController
@RequestMapping("/external-auth")
@PublicIngress
@RequiredArgsConstructor
public class ExternalAuthController {

    /*
     * Services
     */
    private final ExternalLoginService extLoginService;

    // Metodos PUT

    @PutMapping(path = "/refresh", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ExtLoginResponse> extRefreshToken(@Valid @RequestBody ExtRefreshRequest extRefreshRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(extLoginService.extRefreshToken(request, extRefreshRequest));
    }

}
