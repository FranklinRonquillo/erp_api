package co.com.flexiespumas.erp.services.masterusers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.masterusers.MasterUserTypeRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MasterUserTypeService {

    /*
     * Repositories
     * */
    private final MasterUserTypeRepository masterUserTypeRepository;

    /*
     * Services
     * */

    public MasterUserType checkOptionalEmpty(Optional<MasterUserType> optional) {
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.C01MAUT01);
        }
        return optional.get();
    }

    public MasterUserType findMasterUserTypeById(Long id){
        return this.checkOptionalEmpty(masterUserTypeRepository.findById(id));
    }
}
