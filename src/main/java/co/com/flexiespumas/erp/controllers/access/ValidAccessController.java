package co.com.flexiespumas.erp.controllers.access;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.request.auths.AccessRequest;
import co.com.flexiespumas.erp.responses.auths.AccessResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.access.ValidAccessService;

@RestController
@RequestMapping("/valid-access")
@RequiredArgsConstructor
@PublicIngress
public class ValidAccessController {

    /*
     * Services
     */
    private final ValidAccessService validAccessService;

    // Metodos GET
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<AccessResponse> validAccessUser(HttpServletRequest request,
            @RequestParam(name = "module", required = false) String module,
            @RequestParam(name = "permission", required = false) String permission) {
        return new DefaultResponse<>(validAccessService.validAccessUser(request, module, permission));
    }

    // Metodos POST
    @PostMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE }, consumes = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<AccessResponse> validAccessUser(HttpServletRequest accessToken,
            @RequestBody @Valid AccessRequest accessRequest) {
        return new DefaultResponse<>(validAccessService.validAccessPermissionUser(accessToken, accessRequest));
    }

}
