package co.com.flexiespumas.erp.repositories.user;

import co.com.flexiespumas.erp.entities.user.Module;
import co.com.flexiespumas.erp.entities.user.ModuleDependency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModuleDependencyRepository extends JpaRepository<ModuleDependency, Long> {
    void deleteAllByDependency(Module module);

    List<ModuleDependency> findAllByDependency(Module dependency);

//    List<ModuleDependency> findAllByDependant(Module dependency);
}
