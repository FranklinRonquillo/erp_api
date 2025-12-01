package co.com.flexiespumas.erp.services.user;

import com.fasterxml.jackson.databind.ObjectMapper;

import co.com.flexiespumas.erp.entities.audience.Audience;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;
import co.com.flexiespumas.erp.entities.user.Permission;
import co.com.flexiespumas.erp.entities.user.PermissionGroup;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.entities.user.RoleTag;
import co.com.flexiespumas.erp.entities.user.Tag;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.masterusers.MasterUserTypeEnum;
import co.com.flexiespumas.erp.enums.utils.FieldTypeEnum;
import co.com.flexiespumas.erp.enums.utils.StatusEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.user.RoleRepository;
import co.com.flexiespumas.erp.request.user.RolePermissionRequest;
import co.com.flexiespumas.erp.request.user.RoleRequest;
import co.com.flexiespumas.erp.request.utils.FilterRequest;
import co.com.flexiespumas.erp.request.utils.ListAudienceRequest;
import co.com.flexiespumas.erp.responses.users.RoleBasicResponse;
import co.com.flexiespumas.erp.responses.users.RoleDashboardResponse;
import co.com.flexiespumas.erp.responses.users.RoleResponse;
import co.com.flexiespumas.erp.responses.utils.AudienceDetailResponse;
import co.com.flexiespumas.erp.responses.utils.AudienceResponse;
import co.com.flexiespumas.erp.responses.utils.RoleAudienceResponse;
import co.com.flexiespumas.erp.responses.utils.SuccessResponse;
import co.com.flexiespumas.erp.services.audiences.AudienceService;
import co.com.flexiespumas.erp.services.masterusers.MasterUserTypeService;
import co.com.flexiespumas.erp.services.profiles.ProfileAccessSecService;
import co.com.flexiespumas.erp.services.utils.FileGeneratorService;
import co.com.flexiespumas.erp.services.utils.UtilStaticService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Slf4j
@Service
@AllArgsConstructor
public class RoleService {

    /*
     * Repositories
     */
    private final RoleRepository roleRepository;

    /*
     * Services
     */
    private final PermissionService permissionService;
    private final MasterUserTypeService masterUserTypeService;
    private final TagService tagService;
    private final ModuleService moduleService;
    private final ObjectMapper objectMapper;
    private final PermissionGroupService permissionGroupService;
    private final RoleStatusService roleStatusService;
    private final AudienceService audienceService;
    private final ProfileAccessSecService profileAccessSecService;
    private final FileGeneratorService fileGeneratorService;

    public RoleResponse findById(Long id) {
        Role role = this.findWithAudiencesByIdAndDeletedAtIsNull(id);
        return new RoleResponse(role, moduleService.findWithSubmodulesAndPermissionsByRole(id));
    }

    public Role findWithAudiencesByIdAndDeletedAtIsNull(Long id) {
        return this.checkOptionalEmpty(roleRepository.findWithAudiencesByIdAndDeletedAtIsNull(id));
    }

    public Role findByIdAndDeletedAtIsNull(Long id) {
        return this.checkOptionalEmpty(roleRepository.findByIdAndDeletedAtIsNull(id));
    }

    public Role findByIdAndRoleStatusId(Long id) {
        return this.checkOptionalEmpty(roleRepository.findByIdAndRoleStatusId(id, StatusEnum.ACTIVE.getId()));
    }

    public List<RoleBasicResponse> findAllActiveRoles(Long masterUserTypeId, boolean individualAccess) { 
        List<Role> roles = roleRepository.findAllByMasterUserTypeIdAndIndividualAccessOrderByNameAsc(
                masterUserTypeId, individualAccess);
        List<RoleBasicResponse> roleBasicRespons = new ArrayList<>();
        if (!roles.isEmpty()) {
            for (Role role : roles) {
                roleBasicRespons.add(new RoleBasicResponse(role));
            }
        }
        return roleBasicRespons;
    }

    public Page<RoleDashboardResponse> findDashboardRoles(FilterRequest filterRequest, boolean individualAccess) {
        filterRequest.setColumn(UtilStaticService.replaceColumnNameForRoleDashboard(filterRequest.getColumn()));
        Pageable pageable = UtilStaticService.createPageAndSort(filterRequest);
        return roleRepository.findDashboardRoles(pageable, individualAccess)
                .map(r -> new RoleDashboardResponse(r, objectMapper));
    }

    @Transactional
    public RoleResponse save(RoleRequest roleRequest, Users userLogged) {
        existsByName(roleRequest.name());
        Role role = new Role(roleRequest,
                roleStatusService.findById(StatusEnum.DRAFT.getId()),
                masterUserTypeService.findMasterUserTypeById(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId()),
                userLogged);
        if (roleRequest.tagIds() != null && !roleRequest.tagIds().isEmpty()) {
            List<Tag> tags = tagService.findAllById(roleRequest.tagIds());
            Set<RoleTag> roleTags = new HashSet<>();
            tags.forEach(t -> roleTags.add(new RoleTag(role, t)));
            role.setRoleTags(roleTags);
        }
        roleRepository.save(role);
        return new RoleResponse(role);
    }

    @Transactional
    public RoleResponse update(Long id, RoleRequest roleRequest, Users userLogged) {
        Role role = this.findWithAudiencesByIdAndDeletedAtIsNull(id);

        boolean updated = false;
        if (!roleRequest.name().equalsIgnoreCase(role.getName())) {
            existsByName(roleRequest.name());
            role.setName(roleRequest.name());
            updated = true;
        }

        if (!Objects.equals(roleRequest.description(), role.getDescription())) {
            role.setDescription(roleRequest.description());
            updated = true;
        }

        Set<Long> requestedTagIds = roleRequest.tagIds() != null
                ? roleRequest.tagIds()
                : new HashSet<>();
        Iterator<RoleTag> iterator = role.getRoleTags() != null
                ? role.getRoleTags().iterator()
                : Collections.emptyIterator();
        while (iterator.hasNext()) {
            RoleTag roleTag = iterator.next();
            Long tagId = roleTag.getTag().getId();

            if (requestedTagIds.contains(tagId)) {
                requestedTagIds.remove(tagId);
            } else {
                iterator.remove();
                updated = true;
            }
        }

        if (!requestedTagIds.isEmpty()) {
            List<Tag> tags = tagService.findAllById(requestedTagIds);
            tags.forEach(tag -> role.getRoleTags().add(new RoleTag(role, tag)));
            updated = true;
        }

        if (updated) {
            role.setUpdatedAt(LocalDate.now());
            role.setUpdatedBy(userLogged);
            roleRepository.save(role);
        }

        return new RoleResponse(role);
    }

    @Transactional
    public RoleResponse updatePermissions(Long id, RolePermissionRequest rolePermissionRequest, Users userLogged) {
        Role role = this.findWithAudiencesByIdAndDeletedAtIsNull(id);

        boolean updated = false;
        Set<Long> requestedPermissionIds = rolePermissionRequest.permissionIds() != null
                ? rolePermissionRequest.permissionIds()
                : new HashSet<>();
        Iterator<Permission> iterator = role.getPermissions() != null
                ? role.getPermissions().iterator()
                : Collections.emptyIterator();
        while (iterator.hasNext()) {
            Permission permission = iterator.next();
            Long permissionGroupId = permission.getPermissionGroup().getId();

            if (requestedPermissionIds.contains(permissionGroupId)) {
                requestedPermissionIds.remove(permissionGroupId);
            } else {
                iterator.remove();
                updated = true;
            }
        }

        if (!requestedPermissionIds.isEmpty()) {
            List<PermissionGroup> permissionGroups = permissionGroupService.findAllById(requestedPermissionIds);
            permissionGroups.forEach(pg -> role.getPermissions().add(new Permission(role, pg)));
            updated = true;
        }

        if (updated) {
            role.setUpdatedAt(LocalDate.now());
            role.setUpdatedBy(userLogged);
            roleRepository.save(role);
        }

        return new RoleResponse(role, moduleService.findWithSubmodulesAndPermissionsByRole(id));
    }

    @Transactional
    public List<AudienceResponse> assignAudiencesToRol(Long id, ListAudienceRequest listAudienceRequest) {
        Role role = this.findByIdAndDeletedAtIsNull(id);

        if (role.getRoleStatus().getId()
                .equals(StatusEnum.ACTIVE.getId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01ROLE05);
        }

        List<Audience> audiences = this.audienceService
                .createOrUpdateSolAudiencesByRole(role, listAudienceRequest.getAudienceRequests());

        return audiences.stream()
                .map(AudienceResponse::new)
                .toList();
    }

    @Transactional
    public SuccessResponse activate(Long id, Users userLogged) {
        Role role = this.findByIdAndDeletedAtIsNull(id);

        if (!role.getRoleStatus().getId().equals(StatusEnum.DRAFT.getId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01ROLE04);
        }

        role.setRoleStatus(roleStatusService.findById(StatusEnum.ACTIVE.getId()));
        List<Audience> audiences = role.getAudiences();
        if (audiences != null) {
            profileAccessSecService.createProfileAccess(audiences, role);
        }
        role.setUpdatedAt(LocalDate.now());
        role.setUpdatedBy(userLogged);
        roleRepository.save(role);

        return new SuccessResponse(true);
    }

    @Transactional
    public SuccessResponse changeStatus(Long id, Users userLogged) {
        Role role = this.findByIdAndDeletedAtIsNull(id);

        Long statusId = role.getRoleStatus().getId();
        if (statusId.equals(StatusEnum.ACTIVE.getId())) {
            if (verifyUsingRole(id)) {
                throw new BadRequestException(ExceptionCodeEnum.C01ROLE02);
            }
            role.setRoleStatus(roleStatusService.findById(StatusEnum.INACTIVE.getId()));
        } else if (statusId.equals(StatusEnum.INACTIVE.getId())) {
            role.setRoleStatus(roleStatusService.findById(StatusEnum.ACTIVE.getId()));
            List<Audience> audiences = role.getAudiences();
            if (audiences != null) {
                profileAccessSecService.createProfileAccess(audiences, role);
            }
        } else {
            throw new BadRequestException(ExceptionCodeEnum.C01ROLE04);
        }

        role.setUpdatedAt(LocalDate.now());
        role.setUpdatedBy(userLogged);
        roleRepository.save(role);

        return new SuccessResponse(true);
    }

    @Transactional
    public RoleResponse delete(Long id, Users userLogged) {
        Role role = this.findByIdAndDeletedAtIsNull(id);

        if (id == 11) {
            throw new BadRequestException(ExceptionCodeEnum.C01ROLE01);
        }

        Long statusId = role.getRoleStatus().getId();
        if (!statusId.equals(StatusEnum.INACTIVE.getId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01ROLE04);
        }

        if (verifyUsingRole(id)) {
            throw new BadRequestException(ExceptionCodeEnum.C01ROLE02);
        }

        if (role.getRoleTags() != null) {
            role.getRoleTags().clear();
        }

        role.setDeletedAt(LocalDate.now());
        role.setUpdatedBy(userLogged);
        roleRepository.save(role);

        return new RoleResponse(role);
    }

    /*
     * Verifica si un rol se encuentra en uso asignado a algun usuario
     * true= se encuentra asignado
     * false= no se encuentra asignado
     */
    public boolean verifyUsingRole(Long id) {
        Optional<Role> role = roleRepository.verifyUsingRole(id);
        return role.isPresent();
    }

    public List<RoleBasicResponse> findRolesByModulesIdsAndPermissionTypeIds(List<Long> modulesIds,
            List<Long> permissionsIds) {
        return roleRepository.findRolesByModulesIdsAndPermissionTypeIds(modulesIds, permissionsIds).stream()
                .map(this::fillModulesAndPermissionsByRole).toList();
    }

    private void existsByName(String name) {
        if (roleRepository.existsByNameIgnoreCase(name)) {
            throw new BadRequestException(ExceptionCodeEnum.C01ROLE03);
        }
    }

    private RoleBasicResponse fillModulesAndPermissionsByRole(Role role) {
        RoleBasicResponse roleBasicResponse = new RoleBasicResponse();
        roleBasicResponse.setId(role.getId());
        roleBasicResponse.setRoleName(role.getName());
        roleBasicResponse.setModules(permissionService.findPermissionRole(role));
        return roleBasicResponse;
    }

    private Role checkOptionalEmpty(Optional<Role> optional) {
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.N01GNRC01);
        }
        return optional.get();
    }

    public RoleAudienceResponse finAudienceDetailByRoleAndAudience(Long roleId, Long audienceId,
            FilterRequest filterRequest) {
        Role role = this.findByIdAndDeletedAtIsNull(roleId);
        return audienceService.finAudienceDetailByRoleAndAudience(role, audienceId, filterRequest);
    }

    public ResponseEntity<Resource> exportAudienceDetailByRoleAndAudience(Long roleId, Long audienceId,
            FilterRequest filterRequest, String fileType) {
        filterRequest.setPage(0);
        filterRequest.setSize(Integer.MAX_VALUE);
        List<AudienceDetailResponse> audienceData = this
                .finAudienceDetailByRoleAndAudience(roleId, audienceId, filterRequest).getData().getContent();

        List<Map<String, Object>> data;
        Map<String, Long> headers;

        data = audienceData.stream()
                .map(this::convertAudienceDetailResponseToMap)
                .toList();
        headers = getHeadersByAudienceDetailResponse();

        String fileName = "audiencia_" + this.findById(roleId).getName();
        return fileGeneratorService.getResourceResponseEntity(fileType, data, headers, fileName);
    }

    private Map<String, Object> convertAudienceDetailResponseToMap(AudienceDetailResponse response) {
        Map<String, Object> result = new HashMap<>();

        result.put("ID Macropay", response.getUsernameCode());
        result.put("Colaborador", response.getProfileFullName());
        result.put("Puesto", response.getWorkPositionCategoryDenomination());
        result.put("Departamento", response.getDepartmentName());
        result.put("Sucursal", response.getStoreDenomination());
        return result;
    }

    private Map<String, Long> getHeadersByAudienceDetailResponse() {
        Map<String, Long> headers = new LinkedHashMap<>();

        // Headers fijos
        headers.put("ID Macropay", FieldTypeEnum.TEXT.getFieldTypeId());
        headers.put("Colaborador", FieldTypeEnum.TEXT.getFieldTypeId());
        headers.put("Puesto", FieldTypeEnum.TEXT.getFieldTypeId());
        headers.put("Departamento", FieldTypeEnum.TEXT.getFieldTypeId());
        headers.put("Sucursal", FieldTypeEnum.TEXT.getFieldTypeId());

        return headers;
    }
}
