package co.com.flexiespumas.erp.services.masterusers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserAccess;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.repositories.masterusers.MasterUserAccessRepository;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.user.RoleService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MasterUserAccessService {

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

    @Transactional
    public MasterUserAccess updateMasterUserAccess(MasterUser masterUser, Long roleId) {
        Optional<MasterUserAccess> optional = masterUserAccessRepository.findByMasterUser(masterUser);
        if (optional.isEmpty()) {
            return this.createMasterUserAccess(masterUser, roleId);
        } else if (!optional.get().getRole().getId().equals(roleId)) {
            optional.get().setRole(roleService.findByIdAndRoleStatusId(roleId));
            masterUserAccessRepository.save(optional.get());
        }
        return optional.get();
    }

    public boolean validateMasterUserAccess(MasterUser masterUser, Long roleId) {
        return masterUserAccessRepository.validProfileAccess(masterUser, roleId);
    }

    public MasterUserAccess findByMasterUser(MasterUser masterUser) {
        return UtilService.checkOptionalEmpty(masterUserAccessRepository.findByMasterUser(masterUser), ExceptionCodeEnum.C01MAUA01);
    }

    @Transactional
    public void saveAll(List<MasterUserAccess> masterUserAccesses) {
        masterUserAccessRepository.saveAll(masterUserAccesses);
    }
}