package co.com.flexiespumas.erp.controllers.user;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.ModuleVerify;
import co.com.flexiespumas.erp.annotations.PermissionVerify;
import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.utils.ModulesEnum;
import co.com.flexiespumas.erp.enums.utils.PermissionTypeEnum;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.request.user.RolePermissionRequest;
import co.com.flexiespumas.erp.request.user.RoleRequest;
import co.com.flexiespumas.erp.request.utils.FilterRequest;
import co.com.flexiespumas.erp.request.utils.ListAudienceRequest;
import co.com.flexiespumas.erp.responses.users.RoleBasicResponse;
import co.com.flexiespumas.erp.responses.users.RoleDashboardResponse;
import co.com.flexiespumas.erp.responses.users.RoleResponse;
import co.com.flexiespumas.erp.responses.utils.AudienceResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.responses.utils.RoleAudienceResponse;
import co.com.flexiespumas.erp.responses.utils.SuccessResponse;
import co.com.flexiespumas.erp.services.user.RoleService;

import java.util.List;

/**
 * The type Role controller.
 */
@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@ModuleVerify(enumValue = ModulesEnum.ROLES)
public class RoleController {

    /**
     * The Role service
     */
    private final RoleService roleService;

    // ----------METODOS GET----------

    /**
     * Find all active roles default response.
     *
     * @return role list
     */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    @PublicIngress
    public DefaultResponse<List<RoleBasicResponse>> findAllActiveRoles(
            @RequestParam(name = "masterUserTypeId", defaultValue = "1", required = false) Long masterUserTypeId,
            @RequestParam(name = "individualAccess", defaultValue = "true", required = false) boolean individualAccess) {
        return new DefaultResponse<>(roleService.findAllActiveRoles(masterUserTypeId, individualAccess));
    }

    @GetMapping(path = "/dashboard", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Page<RoleDashboardResponse>> findDashboardRoles(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String column,
            @RequestParam(defaultValue = "desc") String order,
            @RequestParam(name = "individualAccess", defaultValue = "false", required = false) boolean individualAccess) {
        return new DefaultResponse<>(
                roleService.findDashboardRoles(new FilterRequest(page, size, column, order), individualAccess));
    }

    /**
     * Find role by id default response.
     *
     * @param id the role id
     * @return role detail
     */
    @GetMapping(path = "/{id}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<RoleResponse> findById(@PathVariable Long id) {
        return new DefaultResponse<>(roleService.findById(id));
    }

    /**
     * Verify using role default response.
     *
     * @param id the role id
     * @return status
     */
    @GetMapping(path = "/{id}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Boolean> verifyUsingRole(@PathVariable Long id) {
        return new DefaultResponse<>(roleService.verifyUsingRole(id));
    }

    @GetMapping(path = "/access", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<RoleBasicResponse>> getPermissionByModuleIdAndPermissionId(
            @RequestParam List<Long> modulesId,
            @RequestParam(required = false) List<Long> permissionsId) {
        return new DefaultResponse<>(roleService.findRolesByModulesIdsAndPermissionTypeIds(modulesId, permissionsId));
    }

    @GetMapping(value = "/{roleId}/audience/{audienceId}")
    public DefaultResponse<RoleAudienceResponse> finByRoleAndAudience(@PathVariable Long roleId,
            @PathVariable Long audienceId,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size,
            @RequestParam(name = "column", defaultValue = "id", required = false) String column,
            @RequestParam(name = "order", defaultValue = "ASC", required = false) String order) {
        return new DefaultResponse<>(roleService.finAudienceDetailByRoleAndAudience(roleId, audienceId,
                new FilterRequest(page, size, column, order)));
    }

    @GetMapping(value = "/{roleId}/audience/{audienceId}/export")
    public ResponseEntity<Resource> exportRoleAudienceAssignments(@PathVariable Long roleId,
            @PathVariable Long audienceId,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size,
            @RequestParam(name = "column", defaultValue = "id", required = false) String column,
            @RequestParam(name = "order", defaultValue = "ASC", required = false) String order,
            @RequestParam String fileType) {
        return roleService.exportAudienceDetailByRoleAndAudience(roleId, audienceId,
                new FilterRequest(page, size, column, order), fileType);
    }

    // ----------METODOS POST----------

    /**
     * Create role default response.
     *
     * @param roleRequest the role request
     * @return role created
     */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @PermissionVerify(enumValue = PermissionTypeEnum.CONFIGURATION)
    public DefaultResponse<RoleResponse> save(@Valid @RequestBody RoleRequest roleRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(
                roleService.save(roleRequest, (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue())));
    }

    // ----------METODOS PUT----------

    /**
     * Update role default response.
     *
     * @param roleRequest the update role request
     * @param id          the role id
     * @return role updated
     */
    @PutMapping(path = "/{id}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @PermissionVerify(enumValue = PermissionTypeEnum.CONFIGURATION)
    public DefaultResponse<RoleResponse> update(@PathVariable Long id,
            @Valid @RequestBody RoleRequest roleRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(roleService.update(id, roleRequest,
                (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue())));
    }

    @PutMapping(path = "/{id}/permissions", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @PermissionVerify(enumValue = PermissionTypeEnum.CONFIGURATION)
    public DefaultResponse<RoleResponse> updatePermissions(@PathVariable Long id,
            @RequestBody RolePermissionRequest rolePermissionRequest,
            HttpServletRequest request) {
        return new DefaultResponse<>(roleService.updatePermissions(id, rolePermissionRequest,
                (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue())));
    }

    @PutMapping(path = "/{id}/audiences", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    @PermissionVerify(enumValue = PermissionTypeEnum.CONFIGURATION)
    public DefaultResponse<List<AudienceResponse>> assignAudiencesByRol(@PathVariable Long id,
            @Valid @RequestBody ListAudienceRequest listAudienceRequest) {
        return new DefaultResponse<>(roleService.assignAudiencesToRol(id, listAudienceRequest));
    }

    // ----------METODOS PATCH----------

    @PatchMapping(path = "/{id}", produces = { MediaType.APPLICATION_JSON_VALUE })
    @PermissionVerify(enumValue = PermissionTypeEnum.CONFIGURATION)
    public DefaultResponse<SuccessResponse> activate(@PathVariable Long id,
            HttpServletRequest request) {
        return new DefaultResponse<>(
                roleService.activate(id, (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue())));
    }

    @PatchMapping(path = "/{id}/status", produces = { MediaType.APPLICATION_JSON_VALUE })
    @PermissionVerify(enumValue = PermissionTypeEnum.STATUS)
    public DefaultResponse<SuccessResponse> changeStatus(@PathVariable Long id,
            HttpServletRequest request) {
        return new DefaultResponse<>(
                roleService.changeStatus(id, (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue())));
    }

    // ----------METODOS DELETE----------

    /**
     * Delete role by id default response.
     *
     * @param id the role id
     * @return role deleted
     */
    @DeleteMapping(path = "/{id}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<RoleResponse> delete(@PathVariable Long id,
            HttpServletRequest request) {
        return new DefaultResponse<>(
                roleService.delete(id, (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue())));
    }
}
