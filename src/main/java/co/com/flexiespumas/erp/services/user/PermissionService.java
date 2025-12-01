package co.com.flexiespumas.erp.services.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.user.ModPermType;
import co.com.flexiespumas.erp.entities.user.Module;
import co.com.flexiespumas.erp.entities.user.ModuleDependency;
import co.com.flexiespumas.erp.entities.user.Permission;
import co.com.flexiespumas.erp.entities.user.PermissionType;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.masterusers.MasterUserTypeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.repositories.user.PermissionRepository;
import co.com.flexiespumas.erp.responses.users.ModPermTypeResponse;
import co.com.flexiespumas.erp.responses.users.PermTypeResponse;

import java.util.*;

@Service
@RequiredArgsConstructor
public class PermissionService {

    private final PermissionRepository permissionRepository;

    private final ModPermTypeService modPermTypeService;

    public List<Permission> findPermissionsByUser(String email) {
        return permissionRepository.findPermissionsByUser(email);
    }

    public List<Permission> findPermissionsByRole(Role role) {
        return permissionRepository.findPermissionsByRole(role);
    }

    public List<ModPermTypeResponse> fillModulesAndPermissionsByUser(Users user) {
        return permissionRepository.findModPermTypeResponseByUser(user);
    }

    public List<ModPermTypeResponse> fillModulesAndPermissionsByUserIdAndUserTypeId(Long userId, Long userTypeId) {
        return permissionRepository.findModPermTypeResponseByUserIdAndUserTypeId(userId, userTypeId).stream()
                .map(ModPermTypeResponse::new)
                .toList();
    }

    public List<ModPermTypeResponse> fillModulesAndPermissionsByRole(Role role) {
        List<Permission> permissionList = permissionRepository.findPermissionsByRole(role);
        List<ModPermTypeResponse> modPermListResponse = new ArrayList<>();

        if (!permissionList.isEmpty()) {
            for (Permission permission : permissionList) {
                if (modPermListResponse.isEmpty() && permission.getModPermType() != null) {
                    this.addPermissionToList(permission, modPermListResponse);
                } else {
                    boolean validFound = this.validPermFound(permission, modPermListResponse);
                    if (!validFound && permission.getModPermType() != null) {
                        this.addPermissionToList(permission, modPermListResponse);
                    }
                }
            }
        }
        return modPermListResponse;
    }

    public void addPermissionToList(Permission permission, List<ModPermTypeResponse> modPermListResponse) {
        ModPermTypeResponse permType = new ModPermTypeResponse();
        List<String> permTypeList = new ArrayList<>();
        permType.setModuleName(permission.getModPermType().getModule().getName());
        permTypeList.add(permission.getModPermType().getPermissionType().getName());
        permType.setPermissionsTypes(permTypeList);
        modPermListResponse.add(permType);
    }

    public PermTypeResponse fillPermissionType(PermTypeResponse  permTypeResponse, String permissionName) {
        if (permissionName.equalsIgnoreCase("read")) {
            permTypeResponse.setRead(true);
        } else if (permissionName.equalsIgnoreCase("write")) {
            permTypeResponse.setWrite(true);
        } else if (permissionName.equalsIgnoreCase("download")) {
            permTypeResponse.setDownload(true);
        } else if (permissionName.equalsIgnoreCase("forward")) {
            permTypeResponse.setForward(true);
        } else if (permissionName.equalsIgnoreCase("close")) {
            permTypeResponse.setClose(true);
        } else if (permissionName.equalsIgnoreCase("process")) {
            permTypeResponse.setRead(true);
        } else if (permissionName.equalsIgnoreCase("cancel")) {
            permTypeResponse.setCancel(true);
        } else {
            throw new BadRequestException(ExceptionCodeEnum.C01PERM01);
        }
        return permTypeResponse;
    }

    public List<ModPermTypeResponse> findPermissionRole(Role role) {
        List<Permission> permissions = this.getPermissionsByRole(role);
        return this.validFillPermissionResponse(permissions);
    }

    public List<ModPermTypeResponse> findPermissionRoleAndProfile(Role role, Profile profile) {
        List<Permission> permissions = this.getPermissionsByRoleAndProfile(role, profile);
        return this.validFillPermissionResponse(permissions);
    }

    public List<ModPermTypeResponse> findPermissionRoleByProfile(Profile profile) {
        return permissionRepository.findModPermTypeResponseByUserIdAndUserTypeId(
                profile.getUser().getId(), MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())
                .stream()
                .map(ModPermTypeResponse::new)
                .toList();
    }

    public List<ModPermTypeResponse> validFillPermissionResponse(List<Permission> permissions) {
        List<ModPermTypeResponse> permissionResponse = new ArrayList<>();
        if (!permissions.isEmpty()) {
            for (Permission perm : permissions) {
                if (permissionResponse.isEmpty()) {
                    this.addPermissionToList(perm, permissionResponse);
                } else {
                    boolean validFound = this.validPermFound(perm, permissionResponse);
                    if (!validFound) {
                        this.addPermissionToList(perm, permissionResponse);
                    }
                }
            }
        }
        return permissionResponse;
    }

    public boolean validPermFound(Permission permission, List<ModPermTypeResponse> permissionResponse) {
        boolean validFound = false;
        for (ModPermTypeResponse modPerType : permissionResponse) {
            if (modPerType.getModuleName().equalsIgnoreCase(permission.getModPermType().getModule().getName())) {
                if (!modPerType.getPermissionsTypes().contains(permission.getModPermType().getPermissionType().getName())) {
                    modPerType.getPermissionsTypes().add(permission.getModPermType().getPermissionType().getName());
                }
                validFound = true;
            }
        }
        return validFound;
    }

    /*Metodo utilizado para buscar los permisos de un role*/
    public List<Permission> getPermissionsByRole(Role role) {
        return permissionRepository.findPermissionsByRole(role);
    }

    public List<Permission> getPermissionsByRoleAndProfile(Role role, Profile profile) {
        return permissionRepository.findPermissionsByRoleAndProfile(role, profile);
    }

    /*Metodo utilizado para buscar los permisos de un role*/
    public List<Permission> getPermissionsByProfile(Profile profile) {
        return permissionRepository.findPermissionsByUser(profile);
    }

    /*Metodo utilizado para eliminar todos los permisos de un role*/
    public void cleanRolePermissions(Role role) {
        permissionRepository.cleanRolePermissions(role.getId());
    }

    @Transactional
    public Permission createPermission(Role role, ModPermType modPermType) {
        Permission permission = new Permission();
        permission.setRole(role);
        permission.setModPermType(modPermType);
        permissionRepository.save(permission);
        return permission;
    }

    /*Metodo para verificar si existen dependencias del modulo relacionado y agregar los respectivos permisos*/
    @Transactional
    protected void verifyandAggregateModuleDependencies(List<Module> moduleListForDependencies, Role role) {
        if (!moduleListForDependencies.isEmpty()) {
            List<Permission> permissionListToAdd = new ArrayList<>();
            for (Module modReq : moduleListForDependencies) {
                List<ModuleDependency> moduleDependencies = modPermTypeService.findAllModuleDependenciesByDependency(modReq);
                if (!moduleDependencies.isEmpty()) {
                    for (ModuleDependency modDep : moduleDependencies) {
                        PermissionType permissionType = modPermTypeService.findPermissionTypeById(1L);
                        Optional<Permission> optional = permissionRepository.findPermissionByRoleAndModPermType_ModuleAndModPermType_PermissionType(role, modDep.getDependant(), permissionType);
                        if (optional.isEmpty()) {
                            ModPermType modPermType = modPermTypeService.createModPermissionTypeByModuleAndPermType(modDep.getDependant(), permissionType);
                            permissionListToAdd.add(this.createPermission(role, modPermType));
                        }
                    }
                }
            }
            permissionRepository.saveAll(permissionListToAdd);
        }
    }

    public List<ModPermTypeResponse> findPermissionRoleByMasterUser(MasterUser masterUser) {
        List<Permission> permissions = this.getPermissionsByMasterUser(masterUser);
        return this.validFillPermissionResponse(permissions);
    }

    /*Metodo utilizado para buscar los permisos de un role*/
    public List<Permission> getPermissionsByMasterUser(MasterUser masterUser) {
        return permissionRepository.findPermissionsByMasterUser(masterUser);
    }

    public List<Permission> findAllById(Set<Long> ids) {
        return permissionRepository.findAllById(ids);
    }
}
