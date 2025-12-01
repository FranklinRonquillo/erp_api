package co.com.flexiespumas.erp.services.access;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.events.TypeEventEnum;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionEnum;
import co.com.flexiespumas.erp.enums.masterusers.MasterUserStatusEnum;
import co.com.flexiespumas.erp.enums.masterusers.MasterUserTypeEnum;
import co.com.flexiespumas.erp.enums.profiles.UserStatusEnum;
import co.com.flexiespumas.erp.enums.utils.ContentMessageEnum;
import co.com.flexiespumas.erp.enums.utils.SubjectMessageEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.ForbiddenException;
import co.com.flexiespumas.erp.objects.utils.BasicTokenInfo;
import co.com.flexiespumas.erp.objects.utils.TokenObject;
import co.com.flexiespumas.erp.repositories.user.UserPhoneRepository;
import co.com.flexiespumas.erp.request.auths.CreatePassRecoveryRequest;
import co.com.flexiespumas.erp.request.auths.ImeiRequest;
import co.com.flexiespumas.erp.request.auths.LoginRequest;
import co.com.flexiespumas.erp.request.auths.LogoutRequest;
import co.com.flexiespumas.erp.request.auths.RefreshRequest;
import co.com.flexiespumas.erp.request.auths.UpdatePassRecoveryRequest;
import co.com.flexiespumas.erp.request.auths.UserRecoveryRequest;
import co.com.flexiespumas.erp.responses.auths.LoginResponse;
import co.com.flexiespumas.erp.responses.auths.SendMessageResponse;
import co.com.flexiespumas.erp.responses.auths.UpdatePassResponse;
import co.com.flexiespumas.erp.responses.users.ModPermTypeResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.responses.utils.ValidResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.masterusers.MasterUserService;
import co.com.flexiespumas.erp.services.user.UserService;
import co.com.flexiespumas.erp.services.utils.EventBridgeService;
import co.com.flexiespumas.erp.services.utils.SenderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class LoginService {

    /*
     * Services
     */

    private final UserService userService;
    private final UtilService utilService;
    private final MasterUserService masterUserService;
    private final ValidAccessService validAccessService;
    private final SenderService senderService;
    private final EventBridgeService eventBridgeService;

    /*
     * Repositories
     */

    private final UserPhoneRepository userPhoneRepository;

    public LoginResponse login(LoginRequest loginRequest) {

        BasicTokenInfo basicTokenInfo;

        if (loginRequest.getUserTypeId() == null ||
                loginRequest.getUserTypeId().equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            Users user = userService.findUserByEmailOrUsernameCode(loginRequest.getEmail());

            // 🔒 Verificar si el usuario está bloqueado o suspendido
            if (user.getUserStatus().getId().equals(UserStatusEnum.SUSPENDED.getUserStatusId())) {
                throw new BadRequestException(ExceptionCodeEnum.C01USER04); // Usuario bloqueado o suspendido
            }

            if (loginRequest.isApp()) {
                if (loginRequest.getImei() == null) {
                    throw new BadRequestException(ExceptionCodeEnum.C01USRP08);
                }
                userService.validAndAddImeiAccess(user, loginRequest);
                userService.validMobileAccess(user);
            }

            Profile profile = userService.findProfileIdByUser(user);
            basicTokenInfo = new BasicTokenInfo(user, profile, userService.findRoleIdByUserId(user.getId()),
                    loginRequest.isApp());

            // 🔑 Validar contraseña
            if (!new BCryptPasswordEncoder().matches(loginRequest.getPassword(), basicTokenInfo.getPassword())) {
                int attempts = user.getPasswordAttempts() + 1;
                userService.increaseLoginAttempts(user);

                if (attempts >= 5) {
                    userService.updateStatusForValidUser(user.getId(), UserStatusEnum.SUSPENDED.getUserStatusId());
                    throw new BadRequestException(ExceptionCodeEnum.C01USER04);
                }

                ErrorDetailResponse errors = new ErrorDetailResponse(
                        ExceptionEnum.REQUEST_EXCEPTION.getCode(),
                        ExceptionEnum.REQUEST_EXCEPTION.getValue(),
                        Collections.singletonList("Invalid password (attempt " + attempts + " of 5)"));
                throw new BadRequestException(new ErrorResponse(errors));
            }

            // ✅ Contraseña correcta → Reiniciar intentos
            if (user.getPasswordAttempts() > 0) {
                user.setPasswordAttempts(0);
                userService.updateInfoUser(user);
            }

        } else {
            MasterUser masterUser = masterUserService.findMasterUserAndValidForSession(loginRequest.getEmail(),
                    loginRequest.getUserTypeId());

            basicTokenInfo = new BasicTokenInfo(masterUser,
                    masterUserService.findRoleIdByMasterUserIdAndUserTypeId(masterUser.getId(),
                            loginRequest.getUserTypeId()),
                    loginRequest.isApp());

            // 🔑 Validar contraseña
            if (!new BCryptPasswordEncoder().matches(loginRequest.getPassword(), basicTokenInfo.getPassword())) {
                int attempts = masterUser.getPasswordAttempts() + 1;
                masterUser.setPasswordAttempts(attempts);

                if (attempts >= 5) {
                    masterUserService.updateStatusForValidMasterUser(masterUser.getId(),
                            loginRequest.getUserTypeId(),
                            MasterUserStatusEnum.SUSPENDED.getMasterUserStatusId());
                    masterUserService.updateInfoUser(masterUser);
                    throw new BadRequestException(ExceptionCodeEnum.C01USER04);
                }

                masterUserService.updateInfoUser(masterUser);
                ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.REQUEST_EXCEPTION.getCode(),
                        ExceptionEnum.REQUEST_EXCEPTION.getValue(),
                        Collections.singletonList("Invalid password (attempt " + attempts + " of 5)"));
                throw new BadRequestException(new ErrorResponse(errors));
            }

            // ✅ Reiniciar contador si la contraseña es correcta
            masterUser.setPasswordAttempts(0);
            masterUserService.updateInfoUser(masterUser);
        }

        return this.validIsAppAndUpdateToken(basicTokenInfo);
    }

    /*
     * Metodo utilizado para eliminar el token relacionado al usuario y cerrar la
     * sesion
     */
    public String closeSession(LogoutRequest logoutRequest, HttpServletRequest tokenRequest) {
        try {
            String token = validAccessService.validateBearerIsEmpty(tokenRequest);
            String email = utilService.decodeEmailJwt(token);
            Long userTypeId = utilService.decodeUserTypeJwt(token);
            Long userId = utilService.decodeUserIdJwt(token);
            BasicTokenInfo basicTokenInfo;
            if (userTypeId.equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
                Users user = userService.findUserByEmail(email);
                Profile profile = userService.findProfileIdByUser(user);
                userService.updateTokenForSession(userId, null, logoutRequest.isApp());
                basicTokenInfo = new BasicTokenInfo(user, profile, null, logoutRequest.isApp());
                // this.updateTokenSessionForServices(basicTokenInfo, null);
            } else {
                MasterUser masterUser = masterUserService.findMasterUserByEmailAndUserType(email, userTypeId);
                masterUserService.updateTokenForSession(userId, null, logoutRequest.isApp());
                basicTokenInfo = new BasicTokenInfo(masterUser, null, logoutRequest.isApp());
            }
            this.updateTokenSessionForServices(basicTokenInfo, null);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return "The session was closed";
    }

    public LoginResponse refreshToken(RefreshRequest refreshRequest, HttpServletRequest tokenRequest) {
        String token = validAccessService.validateBearerIsEmpty(tokenRequest);
        String valid = utilService.decodeRefreshValidJwt(refreshRequest.getRefreshToken());
        String email = validAccessService.decryptStringHash(valid);
        Long userTypeId = utilService.decodeUserTypeJwt(valid);

        BasicTokenInfo basicTokenInfo;

        if (userTypeId.equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            Users user = userService.findUserByEmail(email);
            Profile profile = userService.findProfileIdByUser(user);
            basicTokenInfo = new BasicTokenInfo(user, profile, userService.findRoleIdByUserId(user.getId()),
                    refreshRequest.isApp());
            this.validTokenEqualsForRefresh(token, (refreshRequest.isApp() ? user.getMobileToken() : user.getToken()));
        } else {
            MasterUser masterUser = masterUserService.findMasterUserByEmailAndUserType(email, userTypeId);
            basicTokenInfo = new BasicTokenInfo(masterUser,
                    masterUserService.findRoleIdByMasterUserIdAndUserTypeId(masterUser.getId(), userTypeId),
                    refreshRequest.isApp());
            this.validTokenEqualsForRefresh(token,
                    (refreshRequest.isApp() ? masterUser.getMobileToken() : masterUser.getToken()));
        }

        return this.validIsAppAndUpdateToken(basicTokenInfo);
    }

    private void validTokenEqualsForRefresh(String token, String userToken) {
        if (!userToken.equals(token)) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.SECURITY_EXCEPTION.getCode(),
                    ExceptionEnum.SECURITY_EXCEPTION.getValue(),
                    Collections.singletonList("The token is not the token of the active session"));
            throw new ForbiddenException(new ErrorResponse(errors));
        }
    }

    /*
     * Metodo utilizado para obtener el listado de modulos con sus respectivos
     * permisos que esten relacionados
     * al usuario que se encuentra iniciando sesion por medio del token
     */
    public List<ModPermTypeResponse> findModulesPermissions(HttpServletRequest tokenRequest) {
        String token = validAccessService.validateBearerIsEmpty(tokenRequest);
        Long userTypeId = utilService.decodeUserTypeJwt(token);
        log.info("user Type:" + userTypeId);
        Long userId = utilService.decodeUserIdJwt(token);
        log.info("user Type:" + userId);

        return validAccessService.findModulesPermissionsByUserIdAndUserTypeId(userId, userTypeId);
    }

    public SendMessageResponse userRecovery(UserRecoveryRequest recoveryRequest) {

        if (recoveryRequest.getEmail() == null && !recoveryRequest.isApp()) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.VALIDATION_EXCEPTION.getCode(),
                    ExceptionEnum.REQUEST_EXCEPTION.getValue(),
                    Collections.singletonList("The email or ID is required"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        String email;
        String usernameCode;

        if (recoveryRequest.getUserTypeId() == null ||
                recoveryRequest.getUserTypeId().equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            Users user = this.validFindUserByImeiOrEmail(recoveryRequest.isApp(), recoveryRequest.getImei(),
                    recoveryRequest.getEmail());
            email = user.getEmail();
            usernameCode = user.getUsernameCode();
        } else {
            MasterUser masterUser = masterUserService.findMasterUserAndValidForSession(recoveryRequest.getEmail(),
                    recoveryRequest.getUserTypeId());
            email = masterUser.getEmail();
            usernameCode = masterUser.getUsernameCode();
        }

        boolean sendMail = this.validSendRecoveryMail(email, usernameCode);

        if (!sendMail) {
            throw new BadRequestException(ExceptionCodeEnum.C01SNDR02);
        }

        return new SendMessageResponse(true);
    }

    public Users validFindUserByImeiOrEmail(boolean app, String imei, String email) {

        /*
         * enrollment is disabled
         * if (app) {
         * if (imei == null) {
         * throw new BadRequestException(ExceptionCodeEnum.C01USRP08);
         * }
         * return userService.findUserPhoneByImei(imei).getUser();
         * } else {
         * return userService.findUserByEmailOrUsernameCode(email);
         * }
         */

        return userService.findUserByEmailOrUsernameCode(email);
    }

    public boolean validSendRecoveryMail(String email, String usernameCode) {
        if (email != null) {
            try {
                senderService.sendEmailMessage(email,
                        SubjectMessageEnum.RECOVERY_ACCOUNT.getValue(),
                        ContentMessageEnum.getUserRecoveryMessageEmail(email, usernameCode));
                return true;
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        }
        return false;
    }

    @Transactional
    public SendMessageResponse createPasswordRecovery(CreatePassRecoveryRequest recoveryRequest) {

        int requestedAttempts;
        String email;
        String checkCode = utilService.generateAccessCode();

        if (recoveryRequest.getUserTypeId() == null ||
                recoveryRequest.getUserTypeId().equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            Users user = userService.findUserByEmailOrUsernameCode(recoveryRequest.getEmail());
            requestedAttempts = user.getCodeRequestedTimes();
            email = user.getEmail();
            /*
             * enrollment is disabled
             * if (recoveryRequest.isApp()) {
             * this.validImeiNull(recoveryRequest.getImei());
             * UserPhone userPhone = userService.findUserPhoneByUserAndImei(user,
             * recoveryRequest.getImei());
             * if (!userPhone.isActive()) {
             * throw new BadRequestException(ExceptionCodeEnum.C01USRP12);
             * }
             * }
             */
            user.setCheckCode(checkCode);
            user.setCodeRequestedTimes(user.getCodeRequestedTimes() + 1);
            user.setExpirationCodeDate(LocalDateTime.now().plusDays(1));
            userService.updateInfoUser(user);
        } else {
            MasterUser masterUser = masterUserService.findMasterUserByEmailAndUserType(recoveryRequest.getEmail(),
                    recoveryRequest.getUserTypeId());
            requestedAttempts = masterUser.getCodeRequestedTimes();
            email = masterUser.getEmail();
            masterUser.setCheckCode(checkCode);
            masterUser.setCodeRequestedTimes(masterUser.getCodeRequestedTimes() + 1);
            masterUser.setExpirationCodeDate(LocalDateTime.now().plusDays(1));
            masterUserService.updateInfoUser(masterUser);
        }

        if (requestedAttempts >= 3) {
            throw new BadRequestException(ExceptionCodeEnum.C01USRP03);
        }

        SendMessageResponse sendMessageResponse = new SendMessageResponse();

        senderService.sendEmailMessage(email, SubjectMessageEnum.RECOVERY_ACCOUNT.getValue(),
                ContentMessageEnum.getCheckCodeMessageEmail(checkCode));
        sendMessageResponse.setSend(true);

        return sendMessageResponse;
    }

    public ValidResponse validAccessCode(CreatePassRecoveryRequest recoveryRequest) {

        int requestedAttempts;
        LocalDateTime expirationCodeDate;
        String checkCode;
        Long userId;
        Long userTypeId = MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId();

        if (recoveryRequest.getUserTypeId() == null ||
                recoveryRequest.getUserTypeId().equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            Users user = userService.findUserByEmailOrUsernameCode(recoveryRequest.getEmail());

            /*
             * enrollment is disabled
             * if (recoveryRequest.isApp()) {
             * this.validImeiNull(recoveryRequest.getImei());
             * if (recoveryRequest.getImei() == null) {
             * throw new BadRequestException(ExceptionCodeEnum.C01USRP08);
             * }
             * UserPhone userPhone = userService.findUserPhoneByUserAndImei(user,
             * recoveryRequest.getImei());
             * 
             * if (!userPhone.isActive()) {
             * throw new BadRequestException(ExceptionCodeEnum.C01USRP02);
             * }
             * }
             */

            user.setRequestAttemps(user.getRequestAttemps() + 1);
            userService.updateInfoUser(user);

            requestedAttempts = user.getRequestAttemps();
            expirationCodeDate = user.getExpirationCodeDate();
            checkCode = user.getCheckCode();
            userId = user.getId();
        } else {
            MasterUser masterUser = masterUserService.findMasterUserByEmailAndUserType(recoveryRequest.getEmail(),
                    recoveryRequest.getUserTypeId());
            masterUser.setRequestAttemps(masterUser.getRequestAttemps() + 1);
            masterUserService.updateInfoUser(masterUser);
            requestedAttempts = masterUser.getRequestAttemps();
            expirationCodeDate = masterUser.getExpirationCodeDate();
            checkCode = masterUser.getCheckCode();
            userId = masterUser.getId();
            userTypeId = masterUser.getMasterUserType().getId();
        }

        if (checkCode == null) {
            throw new BadRequestException(ExceptionCodeEnum.C01USRP04);
        }

        this.validAttemptsRecoveryRequest(userId, userTypeId, expirationCodeDate, requestedAttempts,
                checkCode, recoveryRequest.getAccessCode());

        this.clearAttemptsRecoveryRequest(userId, userTypeId);
        return new ValidResponse(true);
    }

    private void validAttemptsRecoveryRequest(Long userId, Long userTypeId,
            LocalDateTime expirationCodeDate, int requestedAttempts,
            String checkCode, String validAccessCode) {

        if (expirationCodeDate.isAfter(LocalDateTime.now())) {
            if (requestedAttempts >= 9) {
                this.validUpdateStatusForUserType(userId, userTypeId);
                throw new BadRequestException(ExceptionCodeEnum.C01USRP06);
            } else if (!checkCode.equals(validAccessCode)) {
                throw new BadRequestException(ExceptionCodeEnum.C01USRP05);
            }
        } else {
            throw new BadRequestException(ExceptionCodeEnum.C01USRP07);
        }
    }

    private void clearAttemptsRecoveryRequest(Long userId, Long userTypeId) {
        if (userTypeId.equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            userService.clearPasswordRequestAttemptsValidByUserId(userId);
        } else {
            masterUserService.clearPasswordRequestAttemptsValidByMasterUserId(userId);
        }
    }

    private void validUpdateStatusForUserType(Long userId, Long userTypeId) {
        if (userTypeId.equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            userService.updateStatusForValidUser(userId, UserStatusEnum.LOCKED.getUserStatusId());
        } else {
            masterUserService.updateStatusForValidMasterUser(userId, userTypeId,
                    MasterUserStatusEnum.LOCKED.getMasterUserStatusId());
        }
    }

    public UpdatePassResponse updatePasswordRecovery(UpdatePassRecoveryRequest updatePassRecoveryRequest) {

        if (!updatePassRecoveryRequest.getPassword().equals(updatePassRecoveryRequest.getConfirmPassword())) {
            throw new ForbiddenException(ExceptionCodeEnum.C01USER06);
        }

        BasicTokenInfo basicTokenInfo;
        String password = new BCryptPasswordEncoder().encode(updatePassRecoveryRequest.getPassword());

        if (updatePassRecoveryRequest.getUserTypeId() == null ||
                updatePassRecoveryRequest.getUserTypeId()
                        .equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            Users user = userService.findUserByEmailOrUsernameCode(updatePassRecoveryRequest.getEmail());
            Profile profile = userService.findProfileIdByUser(user);
            /*
             * enrollment is disabled
             * if (updatePassRecoveryRequest.isApp()) {
             * this.validImeiNull(updatePassRecoveryRequest.getImei());
             * userService.validImeiAccess(user, updatePassRecoveryRequest.getImei());
             * }
             */
            basicTokenInfo = new BasicTokenInfo(user, profile, userService.findRoleIdByUserId(user.getId()),
                    updatePassRecoveryRequest.isApp());
            user.setPassword(password);
            userService.updateInfoUser(user);
        } else {
            MasterUser masterUser = masterUserService.findMasterUserByEmailAndUserType(
                    updatePassRecoveryRequest.getEmail(), updatePassRecoveryRequest.getUserTypeId());
            basicTokenInfo = new BasicTokenInfo(masterUser, masterUserService.findRoleIdByMasterUserIdAndUserTypeId(
                    masterUser.getId(), updatePassRecoveryRequest.getUserTypeId()), updatePassRecoveryRequest.isApp());
            masterUser.setPassword(password);
            masterUserService.updateInfoUser(masterUser);
        }

        LoginResponse loginResponse = this.validIsAppAndUpdateToken(basicTokenInfo);
        return new UpdatePassResponse(loginResponse, ExceptionCodeEnum.C01USER05.getCode());
    }

    public LoginResponse validIsAppAndUpdateToken(BasicTokenInfo basicTokenInfo) {
        LoginResponse loginResponse = utilService.loginToken(basicTokenInfo);

        if (basicTokenInfo.getUserTypeId().equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            userService.updateTokenForSession(basicTokenInfo.getUserId(), loginResponse.getToken(),
                    basicTokenInfo.isMobileAccess());
            // this.updateTokenSessionForServices(basicTokenInfo, loginResponse.getToken());
        } else {
            masterUserService.updateTokenForSession(basicTokenInfo.getUserId(), loginResponse.getToken(),
                    basicTokenInfo.isMobileAccess());
        }
        this.updateTokenSessionForServices(basicTokenInfo, loginResponse.getToken());
        return loginResponse;
    }

    public ValidResponse cancelAccessCode(CreatePassRecoveryRequest recoveryRequest) {

        Long userId;
        Long userTypeId = MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId();

        if (recoveryRequest.getUserTypeId() == null ||
                recoveryRequest.getUserTypeId().equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
            Users user = userService.findUserByEmailOrUsernameCode(recoveryRequest.getEmail());
            /*
             * enrollment is disabled
             * if (recoveryRequest.isApp()) {
             * this.validImeiNull(recoveryRequest.getImei());
             * userService.validImeiAccess(user, recoveryRequest.getImei());
             * }
             */
            userId = user.getId();
        } else {
            MasterUser masterUser = masterUserService.findMasterUserByEmailAndUserType(recoveryRequest.getEmail(),
                    recoveryRequest.getUserTypeId());
            userId = masterUser.getId();
            userTypeId = masterUser.getMasterUserType().getId();
        }
        this.clearAttemptsRecoveryRequest(userId, userTypeId);
        return new ValidResponse(true);
    }

    public void validImeiNull(String imei) {
        if (imei == null) {
            throw new BadRequestException(ExceptionCodeEnum.C01USRP08);
        }
    }

    public ValidResponse enrollmentValidation(ImeiRequest recoveryRequest) {
        return new ValidResponse(userPhoneRepository.existsByImei(recoveryRequest.getImei()));
    }

    public void updateTokenSessionForServices(BasicTokenInfo basicTokenInfo, String token) {
        eventBridgeService.publishEvent(new TokenObject(basicTokenInfo, token),
                TypeEventEnum.USERS_UPDATE_TOKEN_SESSION.getTypeEvent());
    }
}
