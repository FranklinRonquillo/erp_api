package co.com.flexiespumas.erp.controllers.user;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.ModuleVerify;
import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.entities.user.UserStatus;
import co.com.flexiespumas.erp.enums.utils.ModulesEnum;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.user.UserStatusService;

import java.util.List;

/**
 * The type User status controller.
 */
@RestController
@RequestMapping("/users-status")
@PublicIngress
@RequiredArgsConstructor
@Hidden
public class UserStatusController {

    /**
     * The User status service.
     */
    private final UserStatusService userStatusService;

    /**
     * Find all user status default response.
     *
     * @return the user status list
     */
    // Metodos GET
    /* Metodo utilizado para obtener el listado de todos los status de usuario */
    @GetMapping(value = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<UserStatus>> findAllUserStatus() {
        return new DefaultResponse<>(userStatusService.findAllUserStatus());
    }

    /**
     * Find user status by id default response.
     *
     * @param userStatusId the user status id
     * @return the user status detail
     */
    /*
     * Metodo utilizado para buscar el detalladod e un status de usuario mediante su
     * Id
     */
    @GetMapping(value = "/{userStatusId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<UserStatus> findUserStatusById(@PathVariable Long userStatusId) {
        return new DefaultResponse<>(userStatusService.findUserStatusById(userStatusId));
    }

    // Metodos POST

    /**
     * Create user status default response.
     *
     * @param nameRequest the name request
     * @return the user status created
     */
    /* Metodo utilizado para crear un nuevo status de usuario */
    @PostMapping(value = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @ModuleVerify(enumValue = ModulesEnum.USERS)
    public DefaultResponse<UserStatus> createUserStatus(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(userStatusService.createUserStatus(nameRequest));
    }

    // Metodos PUT

    /**
     * Update user status default response.
     *
     * @param updateNameRequest the update name request
     * @param userStatusId      the user status id
     * @return the user status updated
     */
    /*
     * Metodo utilizado para la actualizacion de un estatus de usuario ya existente
     */
    @PutMapping(value = "/{userStatusId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @ModuleVerify(enumValue = ModulesEnum.USERS)
    public DefaultResponse<UserStatus> updateUserStatus(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long userStatusId) {
        return new DefaultResponse<>(userStatusService.updateUserStatus(updateNameRequest, userStatusId));
    }

}
