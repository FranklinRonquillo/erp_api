package co.com.flexiespumas.erp.services.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.user.ModPermType;
import co.com.flexiespumas.erp.entities.user.ModuleDependency;
import co.com.flexiespumas.erp.entities.user.PermissionType;
import co.com.flexiespumas.erp.repositories.user.ModPermTypeRepository;
import co.com.flexiespumas.erp.entities.user.Module;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModPermTypeService {

    private final ModPermTypeRepository modPermTypeRepository;

    private final ModuleService moduleService;
    private final PermissionTypeService permissionTypeService;

    @Transactional
    public ModPermType createModPermissionTypeByModuleAndPermType(Module module, PermissionType permissionType) {
        ModPermType modPermType = new ModPermType();
        modPermType.setModule(module);
        modPermType.setPermissionType(permissionType);
        modPermTypeRepository.save(modPermType);
        return modPermType;
    }


    public List<ModuleDependency> findAllModuleDependenciesByDependency(Module modReq) {
        return moduleService.findAllModuleDependenciesByDependency(modReq);
    }

    public PermissionType findPermissionTypeById(Long permissionTypeId) {
        return permissionTypeService.findPermissionTypeById(permissionTypeId);
    }
}
