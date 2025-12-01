package co.com.flexiespumas.erp.controllers.access;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.responses.auths.AccessResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.access.ValidAccessService;

@RestController
@RequestMapping("/valid-external-access")
@RequiredArgsConstructor
@PublicIngress
public class ValidExtAccessController {

    /*
     * Services
     */
    private final ValidAccessService validAccessService;

    // Metodos GET
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<AccessResponse> validAccessUser(HttpServletRequest request) {
        return new DefaultResponse<>(validAccessService.validExternalAccessUser(request));
    }

}
