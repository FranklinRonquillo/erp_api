package co.com.flexiespumas.erp.services.masterusers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserAccess;
import co.com.flexiespumas.erp.repositories.masterusers.MasterUserAccessRepository;
import co.com.flexiespumas.erp.services.user.RoleService;

@Service
@RequiredArgsConstructor
public class MasterUserAccessSecService {

    /*
     * Repositories
     * */
    private final MasterUserAccessRepository masterUserAccessRepository;

    /*
     * Services
     * */
    private final RoleService roleService;

    @Transactional
    public MasterUserAccess createMasterUserAccess(MasterUser masterUser, Long roleId) {
        MasterUserAccess masterUserAccess = new MasterUserAccess();
        masterUserAccess.setMasterUser(masterUser);
        masterUserAccess.setRole(roleService.findByIdAndRoleStatusId(roleId));
        masterUserAccessRepository.save(masterUserAccess);
        return masterUserAccess;

    }
}