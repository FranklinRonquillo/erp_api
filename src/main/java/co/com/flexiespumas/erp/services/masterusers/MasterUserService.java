package co.com.flexiespumas.erp.services.masterusers;

import co.com.flexiespumas.erp.repositories.masterusers.MasterUserRepository;
import co.com.flexiespumas.erp.request.masterusers.AssignEmailsToProviderRequest;
import co.com.flexiespumas.erp.request.masterusers.CreateMasterUserRequest;
import co.com.flexiespumas.erp.request.masterusers.MasterUserRequest;
import co.com.flexiespumas.erp.request.masterusers.UpdMasterUserRequest;
import co.com.flexiespumas.erp.request.masterusers.UpdMasterUserStatusRequest;
import co.com.flexiespumas.erp.request.masterusers.UpdStatusRequest;
import co.com.flexiespumas.erp.responses.masterusers.MasterUserResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.user.PermissionService;
import co.com.flexiespumas.erp.services.user.RoleService;
import co.com.flexiespumas.erp.services.utils.SenderService;
import co.com.flexiespumas.erp.services.utils.UtilStaticService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserAccess;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserStatus;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.masterusers.MasterUserStatusEnum;
import co.com.flexiespumas.erp.enums.masterusers.MasterUserTypeEnum;
import co.com.flexiespumas.erp.enums.utils.RoleEnum;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.enums.utils.SubjectMessageEnum;
import co.com.flexiespumas.erp.enums.utils.TemplateNamesEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.objects.utils.AuthorizationObject;
import co.com.flexiespumas.erp.objects.utils.ModPermAuthObject;

import java.util.*;

@Service
@RequiredArgsConstructor
public class MasterUserService {

    private final MasterUserRepository masterUserRepository;

    /*
     * Repositories
     */

    /*
     * Services
     */
    private final MasterUserTypeService masterUserTypeService;
    private final MasterUserStatusService masterUserStatusService;
    private final MasterUserAccessService masterUserAccessService;
    private final PermissionService permissionService;
    private final SenderService senderService;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;

    public MasterUser findMasterUserAndValidForSession(String dataLogin, Long userTypeId) {
        Optional<MasterUser> optional = masterUserRepository.findByEmailIgnoreCaseOrUsernameCode(dataLogin, userTypeId);
        if (optional.isEmpty()) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER01);
        }

        if (optional.get().getUserStatus().getId().equals(MasterUserStatusEnum.INACTIVE.getMasterUserStatusId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER02);
        }

        if (optional.get().getUserStatus().getId().equals(MasterUserStatusEnum.LOCKED.getMasterUserStatusId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER03);
        }

        if (optional.get().getUserStatus().getId().equals(MasterUserStatusEnum.SUSPENDED.getMasterUserStatusId())) {
            throw new BadRequestException(ExceptionCodeEnum.C01USER04);
        }

        return optional.get();
    }

    /* Metodo utilizado para actualizar la informacion de un master user */
    @Transactional
    public void updateInfoUser(MasterUser masterUser) {
        masterUserRepository.save(masterUser);
    }

    @Transactional
    public void updateTokenForSession(Long masterUserId, String token, boolean mobileAccess) {
        masterUserRepository.updateTokenForSession(masterUserId, token, mobileAccess);
    }

    public MasterUser findMasterUserByEmailAndUserType(String email, Long userTypeId) {
        return UtilService.checkOptionalEmpty(
                masterUserRepository.findByEmailOrUsernameCodeIgnoreCaseAndUserType(email, userTypeId),
                ExceptionCodeEnum.N01GNR04);
    }

    @Transactional
    public void updateStatusForValidMasterUser(Long masterUserId, Long userTypeId, Long userStatusId) {
        masterUserRepository.updateStatusForValidMasterUser(masterUserId, userTypeId, userStatusId);
    }

    @Transactional
    public void clearPasswordRequestAttemptsValidByMasterUserId(Long masterUserId) {
        masterUserRepository.clearPasswordRequestAttemptsValidByMasterUserId(masterUserId);
    }

    public Long findRoleIdByMasterUserIdAndUserTypeId(Long masterUserId, Long userTypeId) {
        return masterUserRepository.findRoleByMasterUserIdAndUserTypeId(masterUserId, userTypeId);
    }

    @Transactional
    public MasterUserResponse createMasterUser(HttpServletRequest request, CreateMasterUserRequest masterUserRequest) {
        Users userLogged = (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue());
        MasterUserType masterUserType = masterUserTypeService.findMasterUserTypeById(masterUserRequest.getUserTypeId());
        this.checkOptionalNotEmpty(masterUserRepository.findByEmailAndMasterUserTypeIgnoreCase(
                masterUserRequest.getEmail(), masterUserType), ExceptionCodeEnum.C01MUSR01);
        MasterUserStatus status = masterUserStatusService
                .findMasterUserStatusById(MasterUserStatusEnum.DRAFT.getMasterUserStatusId());
        if (masterUserRequest.getStatusId() != null && masterUserRequest.getStatusId().equals(status.getId())) {
            status = masterUserStatusService.findMasterUserStatusById(masterUserRequest.getStatusId());
        }

        MasterUser masterUser = new MasterUser();
        masterUser.setUserStatus(status);
        masterUser.setName(masterUserRequest.getName());
        masterUser.setMasterUserType(masterUserType);
        masterUser.setCreatedBy(userLogged);
        masterUser.setEmail(masterUserRequest.getEmail());
        String password = UtilStaticService.generateRandomAccessPassword(8);
        masterUser.setPassword(new BCryptPasswordEncoder().encode(password));

        masterUserRepository.save(masterUser);
        MasterUserAccess masterUserAccess = new MasterUserAccess();
        if (masterUserRequest.getRoleId() != null) {
            masterUserAccess = masterUserAccessService.createMasterUserAccess(masterUser,
                    masterUserRequest.getRoleId());
        }

        this.fillMasterUserAuthorizationObject(masterUser);

        // if
        // (status.getId().equals(MasterUserStatusEnum.ACTIVE.getMasterUserStatusId()))
        // {
        // this.sendActivationEmail(masterUser, password);
        // }
        return new MasterUserResponse(masterUser, masterUserAccess.getRole());
    }

    @Transactional
    public void fillMasterUserAuthorizationObject(MasterUser masterUser) {
        List<ModPermAuthObject> permissions = permissionService.findPermissionRoleByMasterUser(masterUser)
                .stream()
                .map(ModPermAuthObject::new)
                .toList();
        masterUser.setAuthorizationObject(new AuthorizationObject(permissions));
        masterUserRepository.save(masterUser);
    }

    @Transactional
    public MasterUserResponse updateMasterUser(Long masterUserId, Long masterUserTypeId,
            UpdMasterUserRequest updMasterUserRequest, HttpServletRequest request) {
        MasterUserType masterUserType = masterUserTypeService.findMasterUserTypeById(masterUserTypeId);
        MasterUser masterUser = this.findByMasterUserId(masterUserId, masterUserType);
        boolean updated = false;

        if (updMasterUserRequest.getEmail() != null && !updMasterUserRequest.getEmail().equals(masterUser.getEmail())) {
            this.checkOptionalNotEmpty(
                    masterUserRepository.findByEmailIgnoreCase(updMasterUserRequest.getEmail(),
                            masterUser.getMasterUserType(), masterUser),
                    ExceptionCodeEnum.C01MUSR02);
            masterUser.setEmail(updMasterUserRequest.getEmail());
            if (masterUser.getUserStatus().getId().equals(MasterUserStatusEnum.DRAFT.getMasterUserStatusId())) {
                masterUser.setUserStatus(masterUserStatusService
                        .findMasterUserStatusById(MasterUserStatusEnum.ACTIVE.getMasterUserStatusId()));
            }
            updated = true;
        }

        if (updMasterUserRequest.getName() != null && !masterUser.getName().equals(updMasterUserRequest.getName())) {
            masterUser.setName(updMasterUserRequest.getName());
            updated = true;
        }

        if (updated) {
            Users userLogged = (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue());
            masterUser.setUpdatedBy(userLogged);
            masterUserRepository.save(masterUser);
        }
        MasterUserAccess masterUserAccess = masterUserAccessService.findByMasterUser(masterUser);
        return new MasterUserResponse(masterUser, masterUserAccess.getRole());
    }

    public void checkOptionalNotEmpty(Optional<MasterUser> optional, ExceptionCodeEnum exceptionCodeEnum) {
        if (optional.isPresent()) {
            throw new BadRequestException(exceptionCodeEnum);
        }
    }

    @Transactional
    public MasterUserResponse changeStatus(Long masterUserId, Long masterUserTypeId, UpdStatusRequest updstatusRequest,
            HttpServletRequest request) {
        MasterUserType masterUserType = masterUserTypeService.findMasterUserTypeById(masterUserTypeId);
        MasterUser masterUser = this.findByMasterUserId(masterUserId, masterUserType);
        MasterUserAccess masterUserAccess = masterUserAccessService.findByMasterUser(masterUser);
        if (masterUser.getUserStatus().getId().equals(MasterUserStatusEnum.DRAFT.getMasterUserStatusId())
                && masterUser.getEmail() == null) {
            return new MasterUserResponse(masterUser, masterUserAccess.getRole());
        }
        if (!Objects.equals(masterUser.getUserStatus().getId(), updstatusRequest.getStatusId())) {
            if (updstatusRequest.getStatusId().equals(MasterUserStatusEnum.ACTIVE.getMasterUserStatusId()) &&
                    (masterUser.getUserStatus().getId()
                            .equals(MasterUserStatusEnum.INACTIVE.getMasterUserStatusId()))) {
                masterUser.setUserStatus(masterUserStatusService
                        .findMasterUserStatusById(MasterUserStatusEnum.ACTIVE.getMasterUserStatusId()));
            } else {
                masterUser.setUserStatus(masterUserStatusService
                        .findMasterUserStatusById(MasterUserStatusEnum.INACTIVE.getMasterUserStatusId()));
            }
            masterUser.setToken(null);
            masterUser.setMobileToken(null);
            masterUser.setUpdatedBy((Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue()));
            masterUserRepository.save(masterUser);
        }
        return new MasterUserResponse(masterUser, masterUserAccess.getRole());
    }

    public MasterUser findByMasterUserId(Long masterUserId, MasterUserType masterUserType) {
        return UtilService.checkOptionalEmpty(
                masterUserRepository.findByIdAndMasterUserType(masterUserId, masterUserType),
                ExceptionCodeEnum.C01MUSR03);
    }

    public void sendActivationEmail(MasterUser masterUser, String password) {
        senderService.sendEmailWithTemplate(masterUser.getEmail(), SubjectMessageEnum.ACTIVATION_ACCOUNT.getValue(),
                TemplateNamesEnum.ACTIVATION_EXTERNAL_ACCOUNT.getValue(),
                UtilStaticService.fillParamsEmailActivation(masterUser.getUsernameCode(), password));
    }

    @Transactional
    public List<MasterUserResponse> assignEmailsToProvider(AssignEmailsToProviderRequest assignEmailsToProviderRequest,
            HttpServletRequest request) {
        Users userLogged = (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue());
        MasterUserType masterUserType = masterUserTypeService
                .findMasterUserTypeById(MasterUserTypeEnum.PROVIDERS.getMasterUserTypeId());
        MasterUserStatus active = masterUserStatusService
                .findMasterUserStatusById(MasterUserStatusEnum.ACTIVE.getMasterUserStatusId());
        MasterUserStatus inactive = masterUserStatusService
                .findMasterUserStatusById(MasterUserStatusEnum.INACTIVE.getMasterUserStatusId());
        Role role;
        List<MasterUser> createdMasterUsers = new ArrayList<>();
        List<MasterUser> masterUsers = new ArrayList<>();
        List<MasterUser> sendActivations = new ArrayList<>();
        MasterUserRequest masterUserRequest = assignEmailsToProviderRequest.getToCreate();

        if (masterUserRequest != null) {
            role = roleService.findByIdAndRoleStatusId(RoleEnum.SPECIALIZED_SERVICE_PROVIDER.getRoleId());
            List<ModPermAuthObject> permissions = permissionService.findPermissionRole(role)
                    .stream()
                    .map(ModPermAuthObject::new)
                    .toList();

            List<MasterUserAccess> masterUserAccesses = new ArrayList<>();

            masterUserRequest.getEmails().forEach(email -> {
                this.checkOptionalNotEmpty(masterUserRepository.findByEmailAndMasterUserType(email, masterUserType),
                        ExceptionCodeEnum.C01MUSR01);
                String rawPassword = UtilStaticService.generateRandomAccessPassword(8);
                MasterUser masterUser = new MasterUser(email, masterUserType, masterUserRequest.getName(),
                        assignEmailsToProviderRequest.getLinkedEntityId(),
                        active, userLogged, rawPassword, passwordEncoder.encode(rawPassword), permissions);
                masterUserRepository.save(masterUser);
                masterUser.setUsernameCode(UtilStaticService.generateUserNameCode(masterUser.getId(), masterUserType));

                masterUsers.add(masterUser);
                masterUserAccesses.add(new MasterUserAccess(masterUser, role));
            });
            masterUserAccessService.saveAll(masterUserAccesses);
            createdMasterUsers.addAll(masterUsers);
            sendActivations.addAll(masterUsers);
        } else {
            role = null;
        }

        for (Long id : assignEmailsToProviderRequest.getToActivate()) {
            MasterUser masterUser = findByMasterUserId(id, masterUserType);
            masterUser.setUserStatus(active);
            masterUser.setUpdatedBy(userLogged);
            if (!Objects.equals(masterUser.getLinkedEntityId(), assignEmailsToProviderRequest.getLinkedEntityId())) {
                String rawPassword = UtilStaticService.generateRandomAccessPassword(8);
                masterUser.setRawPassword(rawPassword);
                masterUser.setPassword(passwordEncoder.encode(rawPassword));
                masterUser.setLinkedEntityId(assignEmailsToProviderRequest.getLinkedEntityId());
                sendActivations.add(masterUser);
            }
            masterUsers.add(masterUser);
        }

        for (Long id : assignEmailsToProviderRequest.getToDeactivate()) {
            MasterUser masterUser = findByMasterUserId(id, masterUserType);
            masterUser.setUserStatus(inactive);
            masterUser.setUpdatedBy(userLogged);
            masterUsers.add(masterUser);
        }

        masterUserRepository.saveAll(masterUsers);

        // sendActivations.forEach(masterUser -> this.sendActivationEmail(masterUser,
        // masterUser.getRawPassword()));

        return createdMasterUsers.stream()
                .map(masterUser -> new MasterUserResponse(masterUser, role)).toList();
    }

    @Transactional
    public void updateMasterUserStatus(UpdMasterUserStatusRequest updMasterUserStatusRequest,
            HttpServletRequest request) {
        Set<Long> masterUserIds = updMasterUserStatusRequest.getMasterUserIds();
        MasterUserStatus masterUserStatus = masterUserStatusService
                .findMasterUserStatusById(updMasterUserStatusRequest.getStatusId());
        List<MasterUser> masterUsers = masterUserRepository.findByIdIn(masterUserIds);
        for (MasterUser user : masterUsers) {
            user.setUserStatus(masterUserStatus);
        }
        masterUserRepository.saveAll(masterUsers);
    }
}
