package co.com.flexiespumas.erp.services.masterusers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.masterusers.MasterUserStatus;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.masterusers.MasterUserStatusRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MasterUserStatusService {

    /*
     * Repositories
     * */
    private final MasterUserStatusRepository masterUserStatusRepository;

    /*
     * Services
     * */

    public MasterUserStatus checkOptionalEmpty(Optional<MasterUserStatus> optional) {
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.C01MAUS01);
        }
        return optional.get();
    }

    public MasterUserStatus findMasterUserStatusById(Long id){
        return this.checkOptionalEmpty(masterUserStatusRepository.findById(id));
    }
}
