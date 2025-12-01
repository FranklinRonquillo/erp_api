package co.com.flexiespumas.erp.controllers.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.ModuleVerify;
import co.com.flexiespumas.erp.enums.utils.ModulesEnum;
import co.com.flexiespumas.erp.responses.users.ModuleResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.user.ModuleService;

import java.util.List;

/**
 * The type Module controller.
 */
@RestController
@RequestMapping("/modules")
@RequiredArgsConstructor
@ModuleVerify(enumValue = ModulesEnum.ROLES)
public class ModuleController {

    /**
     * The Module service.
     */
    private final ModuleService moduleService;

    // ----------METODOS GET----------

    /**
     * Find all modules default response.
     *
     * @return module and submodule list
     */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ModuleResponse>> findAll() {
        return new DefaultResponse<>(moduleService.findAll());
    }

    /**
     * Find module by id default response.
     *
     * @param id the module id
     * @return module detail
     */
    @GetMapping(path = "/{id}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ModuleResponse> findById(@PathVariable Long id) {
        return new DefaultResponse<>(moduleService.findById(id));
    }

    /**
     * Verify using module default response.
     *
     * @param id the module id
     * @return status
     */
    @GetMapping(path = "/{id}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Boolean> verifyUsingModule(@PathVariable Long id) {
        return new DefaultResponse<>(moduleService.verifyUsingModule(id));
    }
}
