package co.com.flexiespumas.erp.services.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.user.ModuleDependency;
import co.com.flexiespumas.erp.repositories.user.ModDependencyRepository;
import co.com.flexiespumas.erp.entities.user.Module;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModDependencyService {

    private final ModDependencyRepository moduleDependencyRepository;

    /*Metodo utilizado para listar todas las dependencias de un modulo*/
    public List<ModuleDependency> findAllModuleDependenciesByDependency(Module dependency) {
        return moduleDependencyRepository.findAllByDependency(dependency);
    }

    /*Metodo utilizado para guardar el listado de dependencias de un modulo*/
    @Transactional
    public void addModuleDependencies(List<ModuleDependency> dependenciesModules) {
        moduleDependencyRepository.saveAll(dependenciesModules);
    }

    /*Metodo utilizado para eliminar las relaciones de las dependencias de un modulo*/
    @Transactional
    public void clearModuleDependencies(Module module) {
        moduleDependencyRepository.
deleteAllByDependency(module);
    }

    /*Metodo para listar las relaciones de dependencias y modulos*/
    public List<ModuleDependency> findAllModuleDependencies() {
        return moduleDependencyRepository.findAll();
    }

}
