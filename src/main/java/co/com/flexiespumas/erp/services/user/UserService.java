package co.com.flexiespumas.erp.services.user;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.user.PersonalIdType;
import co.com.flexiespumas.erp.entities.user.UserPhone;
import co.com.flexiespumas.erp.entities.user.UserStatus;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.profiles.UserStatusEnum;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.objects.utils.AuthorizationObject;
import co.com.flexiespumas.erp.repositories.user.UserRepository;
import co.com.flexiespumas.erp.request.auths.LoginRequest;
import co.com.flexiespumas.erp.request.user.UpdEmailRequest;
import co.com.flexiespumas.erp.request.user.UpdUserStatusRequest;
import co.com.flexiespumas.erp.request.user.UserRequest;
import co.com.flexiespumas.erp.responses.users.UserResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.responses.utils.PageResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.utils.UtilStaticService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class UserService {

    private final UtilService utilService;

    private final UserPhoneService userPhoneService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    PersonalIdTypeService personalIdTypeService;

    @Autowired
    RoleService roleService;

    @Autowired
    UserStatusService userStatusService;

    @Value("${spring.service.change.pass.url.bo}")
    String changePassUrlBackOffice;

    @Value("${spring.service.change.pass.url.wo}")
    String changePassUrlBackWorker;

    public Users findUserById(Long userId) {
        Optional<Users> user = userRepository.findById(userId);
        if (user.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The user was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return user.get();
    }

    public List<Users> findAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public Users createUser(UserRequest userRequest, HttpServletRequest tokenRequest) {
        Optional<Users> optionalUser = userRepository.findByEmailIgnoreCase(userRequest.getEmail());
        if (!optionalUser.isEmpty()) {
                    Collections.singletonList("The email " + userRequest.getEmail() + " already exist");
            throw new BadRequestException(ExceptionCodeEnum.C01USER33);
        }

        String token = tokenRequest.getHeader("Authorization").split(" ")[1];
        Users user = new Users();
        user.setCreatedAt(LocalDate.now());
        user.setEmail(userRequest.getEmail());
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setPersonalId(userRequest.getPersonalId());
        user.setCreatedBy(this.findUserByEmail(utilService.decodeEmailJwt(token)));
        user.setPersonalIdType(personalIdTypeService.findPersonalIdTypeById(userRequest.getPersonalIdType()));
        user.setUserStatus(userStatusService.findUserStatusById(1L)); // Siempre se registran en status activo
        user.setSuperadmin(false); // Por defecto se deja superadmin false
        user.setPassword(utilService.encodePassword(userRequest.getPassword()));

        userRepository.save(user);

        // Se envia el correo para que ingresen a cambiar el password
        // token = utilService.generateTokenRecovery(user.getEmail());
        // String subject = "RegisterUser";
        // String url = changePassUrlBackOffice + "/" + token;
        // if (user.getRole().isWorker()) {
        // url = changePassUrlBackWorker + "/" + token;
        // }
        // String message = "A password change request has been sent \n " +
        // "Ingresa al link para continuar: " + url + " El token expira en 24 horas.";

        // utilService.sendTemplate(user.getEmail(), subject, message);

        // UserRecovery createPassRecovery = new UserRecovery();
        // createPassRecovery.setEmail(user.getEmail());
        // createPassRecovery.setExpirationDate(LocalDateTime.now().plusDays(1));
        // createPassRecovery.setToken(token);
        // userRecoveryService.updateUserRecovery(createPassRecovery);

        return user;
    }

    public UserResponse updateUser(UserRequest userRequest, Long userId, HttpServletRequest tokenRequest) {
        Users user = this.findUserById(userId);
        String token = tokenRequest.getHeader("Authorization").split(" ")[1];
        // Users userToken = this.findUserByEmail(utilService.decodeEmailJwt(token));

        // Validacion para que no se pueda editar un super admin a menos que sea otro
        // superadmin
        // if (user.isSuperadmin() && !userToken.isSuperadmin()) {
        // ErrorDetailResponse errors = new ErrorDetailResponse("C01USR02", "Request
        // exception",
        // Collections.singletonList("You do not have permissions to update this
        // user"));
        // throw new BadRequestException(new ErrorResponse(errors));
        // }

        if (!user.getEmail().equals(userRequest.getEmail())) {
            Optional<Users> optionalUser = userRepository.findByEmailIgnoreCase(userRequest.getEmail());
            if (!optionalUser.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01USR01", "Request exception",
                        Collections.singletonList("The email " + userRequest.getEmail() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            user.setEmail(userRequest.getEmail());
        }
        if (!user.getPersonalIdType().getId().equals(userRequest.getPersonalIdType())) {
            PersonalIdType personalIdType = personalIdTypeService
                    .findPersonalIdTypeById(userRequest.getPersonalIdType());
            user.setPersonalIdType(personalIdType);
        }

        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setPersonalId(userRequest.getPersonalId());
        user.setUpdatedAt(LocalDate.now());
        // user.setUpdatedBy(userToken);
        userRepository.save(user);

        return new UserResponse(user);
    }

    public UserResponse deleteUserById(Long userId, HttpServletRequest tokenRequest) {
        String token = tokenRequest.getHeader("Authorization").split(" ")[1];
        // Users userToken = this.findUserByEmail(utilService.decodeEmailJwt(token));
        Users user = this.findUserById(userId);
        if (user.isSuperadmin()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01USR03", "Request exception",
                    Collections.singletonList(
                            "The user " + user.getEmail() + " cannot be deleted because is a superadmin"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        // if (user.equals(userToken)) {
        // ErrorDetailResponse errors = new ErrorDetailResponse("C01USR04", "Request
        // exception",
        // Collections.singletonList("The user " + user.getEmail() + " cannot be updated
        // by himself"));
        // throw new BadRequestException(new ErrorResponse(errors));
        // }
        UserStatus userStatus = userStatusService.findUserStatusById(2L);
        user.setUserStatus(userStatus);
        userRepository.save(user);
        return new UserResponse(user);
    }

    public UserResponse updateStatusUser(Long userId, HttpServletRequest tokenRequest) {
        Optional<Users> user = userRepository.findById(userId);
        String token = tokenRequest.getHeader("Authorization").split(" ")[1];
        // Users userToken = this.findUserByEmail(utilService.decodeEmailJwt(token));

        if (user.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The user was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }

        // Validacion para que no se pueda editar un super admin a menos que sea otro
        // superadmin
        // if (user.get().isSuperadmin() && !userToken.isSuperadmin()) {
        // ErrorDetailResponse errors = new ErrorDetailResponse("C01USR02", "Request
        // exception",
        // Collections.singletonList("You do not have permissions to update this
        // user"));
        // throw new BadRequestException(new ErrorResponse(errors));
        // }

        // if (user.get().getId().equals(userToken.getId())) {
        // ErrorDetailResponse errors = new ErrorDetailResponse("C01USR04", "Request
        // exception",
        // Collections.singletonList("The user " + user.get().getEmail() + " cannot be
        // updated by himself"));
        // throw new BadRequestException(new ErrorResponse(errors));
        // }

        if (user.get().getUserStatus().getName().equalsIgnoreCase("Active")) {
            UserStatus userStatus = userStatusService.findUserStatusById(3L);
            user.get().setUserStatus(userStatus);
            user.get().setUpdatedAt(LocalDate.now());
            // user.get().setUpdatedBy(userToken);
            user.get().setToken(null);
        } else if (user.get().getUserStatus().getName().equalsIgnoreCase("Blocked")) {
            UserStatus userStatus = userStatusService.findUserStatusById(1L);
            user.get().setUserStatus(userStatus);
            user.get().setUpdatedAt(LocalDate.now());
            // user.get().setUpdatedBy(userToken);
        }

        userRepository.save(user.get());

        return new UserResponse(user.get());
    }

    public PageResponse fillPageUserResponse(Page<Users> pageRequest, Object contentRequest) {

        PageResponse pageResponse = new PageResponse();
        pageResponse.setContent(contentRequest);
        pageResponse.setPageable(pageRequest.getPageable());
        pageResponse.setLast(pageRequest.isLast());
        pageResponse.setTotalPages(pageRequest.getTotalPages());
        pageResponse.setTotalElements(pageRequest.getTotalElements());
        pageResponse.setSize(pageRequest.getSize());
        pageResponse.setNumber(pageRequest.getNumber());
        pageResponse.setSort(pageRequest.getSort());
        pageResponse.setFirst(pageRequest.isFirst());
        pageResponse.setNumberOfElements(pageRequest.getNumberOfElements());
        pageResponse.setEmpty(pageRequest.isEmpty());

        return pageResponse;
    }

    //
    //
    //
    //
    //

    public Users findUserByEmailOrUsernameCode(String dataLogin) {
        Optional<Users> optional = userRepository.findByEmailIgnoreCaseOrUsernameCode(dataLogin, dataLogin);
        if (optional.isEmpty()) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER01);
        }

        if (optional.get().getUserStatus().getId().equals(UserStatusEnum.INACTIVE.getUserStatusId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER02);
        }

        if (optional.get().getUserStatus().getId().equals(UserStatusEnum.LOCKED.getUserStatusId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER03);
        }

        if (optional.get().getUserStatus().getId().equals(UserStatusEnum.SUSPENDED.getUserStatusId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER04);
        }

        return optional.get();
    }

    public Users findUserByEmail(String email) {
        Optional<Users> optional = userRepository.findByEmailIgnoreCase(email);
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.N01GNR04);
        }
        return optional.get();
    }

    @Transactional
    public void increaseLoginAttempts(Users user) {
        user.setPasswordAttempts(user.getPasswordAttempts() + 1);
        userRepository.save(user);
    }

    /* Metodo utilizado para actualizar la informacion de un usuario */
    @Transactional
    public void updateInfoUser(Users user) {
        userRepository.save(user);
    }

    public String findFullNameProfileByUserId(Long userId) {
        return userRepository.findFullNameProfileByUserId(userId);
    }

    public Profile findProfileIdByUser(Users user) {
        return userRepository.findProfileIdByUserId(user);
    }

    public Long findRoleIdByUserId(Long userId) {
        return userRepository.findRoleIdByUserId(userId);
    }

    public void validImeiAccess(Users user, String imei) {
        userPhoneService.validImeiAccess(user, imei);
    }

    public void validAndAddImeiAccess(Users user, LoginRequest loginRequest) {
        userPhoneService.validAndAddImeiAccessTemporary(user, loginRequest);
    }

    public String findPhoneNumberByUserId(Long userId) {
        return userRepository.findPhoneNumberByUserId(userId);
    }

    public UserPhone findUserPhoneByImei(String imei) {
        return userPhoneService.findUserPhoneByImei(imei);
    }

    public UserPhone findUserPhoneByUserAndImei(Users user, String imei) {
        return userPhoneService.findUserPhoneByUserAndImei(user, imei);
    }

    @Transactional
    public void updateInfoUserPhone(UserPhone userPhone) {
        userPhoneService.updateInfoUserPhone(userPhone);
    }

    public UserStatus findUserStatusById(Long userStatusId) {
        return userStatusService.findUserStatusById(userStatusId);
    }

    @Transactional
    public void clearPasswordRequestAttemptsValidByUserId(Long userId) {
        userRepository.clearPasswordRequestAttemptsValidByUserId(userId);
    }

    public void checkOptionalNotEmpty(Optional<Users> optional) {
        if (optional.isPresent()) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER11);
        }
    }

    public Users checkOptionalEmpty(Optional<Users> optional) {
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.C01USER01);
        }
        return optional.get();
    }

    @Transactional
    public Users createFirstTimeUser(String email, Users userLogged) {
        this.checkOptionalNotEmpty(userRepository.findByEmailIgnoreCase(email));
        Users users = new Users();
        users.setUserStatus(userStatusService.findUserStatusById(1L));
        users.setEmail(email);
        users.setCreatedBy(userLogged);
        userRepository.save(users);
        users.setUsernameCode(UtilStaticService.generateUserNameCode(users.getId(), null));
        userRepository.save(users);
        return users;
    }

    @Transactional
    public void validUpdateEmail(Users user, String email, Users userLogged) {
        if (!user.getEmail().equalsIgnoreCase(email)) {
            this.checkOptionalNotEmpty(userRepository.findByEmailIgnoreCase(email));
            user.setEmail(email);
            user.setUpdatedBy(userLogged);
            user.setToken(null);
            user.setMobileToken(null);
            userRepository.save(user);
        }
    }

    @Transactional
    public void validExistsEmail(Long profileId, String email) {
        if (userRepository.validExistEmail(profileId, email)) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER33);
        }
    }

    @Transactional
    public void updateUserStatus(Users user, Long userStatusId, Users userLogged) {
        user.setUserStatus(userStatusService.findUserStatusById(userStatusId));
        user.setUpdatedBy(userLogged);
        user.setToken(null);
        user.setMobileToken(null);
        userRepository.save(user);
    }

    @Transactional
    public void cleanSession(Users user) {
        user.setToken(null);
        user.setMobileToken(null);
        userRepository.save(user);
    }

    public void validMobileAccess(Users user) {
        if (!userRepository.validMobileAccess(user)) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER01);
        }
    }

    @Transactional
    public void updateUserStatus(UpdUserStatusRequest updUserStatusRequest, HttpServletRequest request) {
        Users userLogged = (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue());
        Users user = this.checkOptionalEmpty(userRepository.findById(updUserStatusRequest.getUserId()));
        updateUserStatus(user, updUserStatusRequest.getUserStatus(), userLogged);
    }

    public void validExistsEmail(String email, Long userId) {
        if (userRepository.existsByEmailIgnoreCaseAndIdNot(email, userId)) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER33);
        }
    }

    @Transactional
    public void updateUserEmail(UpdEmailRequest updEmailRequest, HttpServletRequest request) {
        Users userLogged = (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue());
        Users user = this.checkOptionalEmpty(userRepository.findById(updEmailRequest.getUserId()));

        validUpdateEmail(user, updEmailRequest.getEmail(), userLogged);
    }

    @Transactional
    public void updateTokenForSession(Long userId, String token, boolean mobileAccess) {
        userRepository.updateTokenForSession(userId, token, mobileAccess);
    }

    public void updateStatusForValidUser(Long userId, Long userStatusId) {
        userRepository.updateStatusForValidUser(userId, userStatusId);
    }

    public Profile findProfileIdByUsernameCode(String usernameCode) {
        return userRepository.findProfileIdByUsernameCode(usernameCode);
    }

    public AuthorizationObject findAuthObjectProfileByUser(Users user) {
        return userRepository.findAuthObjectProfileByUserId(user).orElse(new AuthorizationObject());
    }
}
