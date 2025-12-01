package co.com.flexiespumas.erp.services.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.user.ExternalUser;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.repositories.user.ExternalUserRepository;
import co.com.flexiespumas.erp.services.UtilService;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ExternalUserService {

    /*
     * Repositories
     * */
    private final ExternalUserRepository externalUserRepository;


    public ExternalUser checkOptionalEmpty(Optional<ExternalUser> optional) {
        return UtilService.checkOptionalEmpty(optional, ExceptionCodeEnum.C01USER01);
    }

    public ExternalUser findByUsername(String username) {
        return this.checkOptionalEmpty(externalUserRepository.findByUsername(username));
    }


}
