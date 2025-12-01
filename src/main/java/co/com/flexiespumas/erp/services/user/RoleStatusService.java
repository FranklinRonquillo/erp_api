package co.com.flexiespumas.erp.services.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.user.RoleStatus;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.user.RoleStatusRepository;

@Service
@RequiredArgsConstructor
public class RoleStatusService {

    /*
     * Repositories
     * */
    private final RoleStatusRepository roleStatusRepository;

    public RoleStatus findById(Long id) {
        return this.roleStatusRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(ExceptionCodeEnum.C01ROLES01));
    }
}
