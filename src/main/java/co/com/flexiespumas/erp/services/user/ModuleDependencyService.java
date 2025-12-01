package co.com.flexiespumas.erp.services.user;

import co.com.flexiespumas.erp.entities.user.Module;
import co.com.flexiespumas.erp.entities.user.ModuleDependency;
import co.com.flexiespumas.erp.repositories.user.ModuleDependencyRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModuleDependencyService {

    @Autowired
    ModuleDependencyRepository moduleDependencyRepository;

    @Transactional
    public void addModuleDependencies(List<ModuleDependency> dependenciesModules) {
        moduleDependencyRepository.saveAll(dependenciesModules);
    }

    public void clearModuleDependencies(Module module) {
        moduleDependencyRepository.deleteAllByDependency(module);
    }

    public List<ModuleDependency> findAllModuleDependencies(){
        return moduleDependencyRepository.findAll();
    }

    public List<ModuleDependency> findAllModuleDependenciesByDependency(Module dependency){
        return moduleDependencyRepository.findAllByDependency(dependency);
    }

//    public List<ModuleDependency> findAllModuleDependenciesByDependant(Module dependency){
//        return moduleDependencyRepository.findAllByDependant(dependency);
//    }
}
