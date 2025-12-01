package co.com.flexiespumas.erp.services.user;

import com.fasterxml.jackson.databind.ObjectMapper;

import co.com.flexiespumas.erp.entities.user.Module;
import co.com.flexiespumas.erp.entities.user.ModuleDependency;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.projections.users.ModuleProjection;
import co.com.flexiespumas.erp.repositories.user.ModuleRepository;
import co.com.flexiespumas.erp.responses.users.ModuleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ModuleService {

    private final ModuleRepository moduleRepository;

    private final ModDependencyService modDependencyService;
    private final ObjectMapper objectMapper;

    public List<ModuleResponse> findAll() {
        return moduleRepository.
        findAllByParentIsNullAndIsVisibleTrueAndIsActiveTrueOrderByPositionAsc().stream()
                .map(ModuleResponse::new)
                .toList();
    }

    public ModuleResponse findById(Long id) {
        ModuleProjection moduleProjection = this.checkOptionalEmpty(moduleRepository.findWithSubmodulesAndPermissionsById(id));
        return new ModuleResponse(moduleProjection, objectMapper);
    }

    public List<ModuleResponse> findWithSubmodulesAndPermissionsByRole(Long roleId) {
        return moduleRepository.findWithSubmodulesAndPermissionsByRole(roleId).stream()
                .map(m ->  new ModuleResponse(m, objectMapper))
                .toList();
    }

    public boolean verifyUsingModule(Long moduleId) {
        Optional<Module> module = moduleRepository.verifyUsingModule(moduleId);
        return !module.isEmpty();
    }

    public List<ModuleDependency> findAllModuleDependenciesByDependency(Module dependency) {
        return modDependencyService.findAllModuleDependenciesByDependency(dependency);
    }

    private <T> T checkOptionalEmpty(Optional<T> optional) {
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.N01GNRC01);
        }
        return optional.get();
    }

    private void checkOptionalNotEmpty(Optional<Module> optional) {
        if (optional.isPresent()) {
            throw new BadRequestException(ExceptionCodeEnum.C01GNRC01);
        }
    }
}