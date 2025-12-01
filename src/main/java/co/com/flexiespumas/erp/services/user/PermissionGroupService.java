package co.com.flexiespumas.erp.services.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.user.PermissionGroup;
import co.com.flexiespumas.erp.repositories.user.PermissionGroupRepository;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PermissionGroupService {

    private final PermissionGroupRepository permissionGroupRepository;

    public List<PermissionGroup> findAllById(Set<Long> ids) {
        return permissionGroupRepository.findAllById(ids);
    }
}
