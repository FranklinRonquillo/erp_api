package co.com.flexiespumas.erp.repositories.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.user.ModuleDependency;
import co.com.flexiespumas.erp.entities.user.Module;

import java.util.List;

@Repository
public interface ModDependencyRepository extends JpaRepository<ModuleDependency, Long> {
    List<ModuleDependency> findAllByDependency(Module dependency);

    void deleteAllByDependency(Module module);
}
