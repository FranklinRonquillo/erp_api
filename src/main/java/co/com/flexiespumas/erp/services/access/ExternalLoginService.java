package co.com.flexiespumas.erp.services.access;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.user.ExternalUser;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.ForbiddenException;
import co.com.flexiespumas.erp.repositories.user.ExternalUserRepository;
import co.com.flexiespumas.erp.request.auths.ExtLoginRequest;
import co.com.flexiespumas.erp.request.auths.ExtRefreshRequest;
import co.com.flexiespumas.erp.responses.auths.ExtLoginResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.user.ExternalUserService;

import java.util.Collections;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ExternalLoginService {

    /*
     * Services
     * */

    private final UtilService utilService;
    private final ValidAccessService validAccessService;
    private final ExternalUserService externalUserService;

    /*
     * Repositories
     * */

    private final ExternalUserRepository externalUserRepository;

    @Transactional
    public ExtLoginResponse externalLogin(ExtLoginRequest extLoginRequest) {
        ExternalUser externalUser = externalUserService.findByUsername(extLoginRequest.getUsername());
        if (!new BCryptPasswordEncoder().matches(extLoginRequest.getPassword(), externalUser.getPassword())) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.REQUEST_EXCEPTION.getCode(), ExceptionEnum.REQUEST_EXCEPTION.getValue(),
                    Collections.singletonList("Invalid password"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ExtLoginResponse loginResponse = utilService.externalLoginToken(externalUser);
        externalUser.setToken(loginResponse.getToken());
        externalUserRepository.save(externalUser);
        return loginResponse;
    }

    public String externalCloseSession(HttpServletRequest tokenRequest) {
        String token = validAccessService.validateBearerIsEmpty(tokenRequest);
        String username = utilService.decodeUsernameJwt(token);
        Optional<ExternalUser> extUser = externalUserRepository.findByUsername(username);
        if (extUser.isPresent()) {
            extUser.get().setPassword(null);
            externalUserRepository.save(extUser.get());
        }
        return "The session was closed";
    }

    public ExtLoginResponse extRefreshToken(HttpServletRequest tokenRequest,
                                         ExtRefreshRequest extRefreshRequest) {
        String token = validAccessService.validateBearerIsEmpty(tokenRequest);
        String valid = utilService.decodeRefreshValidJwt(extRefreshRequest.getRefreshToken());
        String username = validAccessService.decryptStringHash(valid);
        ExternalUser extUser = externalUserService.findByUsername(username);

        if (!extUser.getToken().equals(token)) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.SECURITY_EXCEPTION.getCode(), ExceptionEnum.SECURITY_EXCEPTION.getValue(),
                    Collections.singletonList("The token is not the token of the active session"));
            throw new ForbiddenException(new ErrorResponse(errors));
        }
        ExtLoginResponse loginResponse = utilService.externalLoginToken(extUser);
        extUser.setToken(loginResponse.getToken());
        externalUserRepository.save(extUser);
        return loginResponse;
    }
}
