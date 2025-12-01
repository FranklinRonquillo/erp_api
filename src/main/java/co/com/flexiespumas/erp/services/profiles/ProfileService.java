package co.com.flexiespumas.erp.services.profiles;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.profiles.ProfileAccess;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.profiles.ProfileFieldValuesEnum;
import co.com.flexiespumas.erp.enums.profiles.ProfileStatusEnum;
import co.com.flexiespumas.erp.enums.profiles.UserStatusEnum;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.enums.utils.SubjectMessageEnum;
import co.com.flexiespumas.erp.enums.utils.TemplateNamesEnum;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.objects.profiles.FilterProfile;
import co.com.flexiespumas.erp.objects.profiles.ProfAuthObj;
import co.com.flexiespumas.erp.objects.profiles.UpdStatusObj;
import co.com.flexiespumas.erp.objects.utils.AuthorizationObject;
import co.com.flexiespumas.erp.objects.utils.FileDocument;
import co.com.flexiespumas.erp.objects.utils.ModPermAuthObject;
import co.com.flexiespumas.erp.projections.integrations.ProfileForEmailProjection;
import co.com.flexiespumas.erp.projections.integrations.ProfilesListForRegisterInIntegration;
import co.com.flexiespumas.erp.repositories.profiles.ProfileRepository;
import co.com.flexiespumas.erp.request.profiles.LogoutProfRequest;
import co.com.flexiespumas.erp.request.profiles.ProfileRequest;
import co.com.flexiespumas.erp.request.profiles.UpdProfileRequest;
import co.com.flexiespumas.erp.request.profiles.UpdstatusRequest;
import co.com.flexiespumas.erp.request.profiles.UsernameCodeRequest;
import co.com.flexiespumas.erp.request.profiles.vendorgroups.VendorGroupAssignmentDetailRequest;
import co.com.flexiespumas.erp.request.profiles.vendorgroups.VendorGroupAssignmentsRequest;
import co.com.flexiespumas.erp.request.syncservices.GroupAssignRequest;
import co.com.flexiespumas.erp.request.syncservices.SimplyEntityRequest;
import co.com.flexiespumas.erp.request.syncservices.StoreSyncRequest;
import co.com.flexiespumas.erp.request.syncservices.UpdProfApprovalManager;
import co.com.flexiespumas.erp.request.syncservices.UpdProfHumanCapitalManager;
import co.com.flexiespumas.erp.request.syncservices.UpdProfileSyncRequest;
import co.com.flexiespumas.erp.request.syncservices.WorkPosRequest;
import co.com.flexiespumas.erp.request.utils.CostCenterRequest;
import co.com.flexiespumas.erp.request.utils.FileRequest;
import co.com.flexiespumas.erp.request.utils.FilterRequest;
import co.com.flexiespumas.erp.request.utils.StoreRequest;
import co.com.flexiespumas.erp.request.utils.WorkPosCategoryRequest;
import co.com.flexiespumas.erp.request.utils.WorkPositionRequest;
import co.com.flexiespumas.erp.responses.integrations.ColumnTResponse;
import co.com.flexiespumas.erp.responses.integrations.ProfilesRespNotiResponse;
import co.com.flexiespumas.erp.responses.profiles.ProfileResponse;
import co.com.flexiespumas.erp.responses.profiles.UsernameCodeResponse;
import co.com.flexiespumas.erp.responses.utils.SuccessResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.user.PermissionService;
import co.com.flexiespumas.erp.services.user.PersonalIdTypeService;
import co.com.flexiespumas.erp.services.user.UserService;
import co.com.flexiespumas.erp.services.utils.SenderService;
import co.com.flexiespumas.erp.services.utils.UtilStaticService;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProfileService {

    private final PersonalIdTypeService personalIdTypeService;

    /*
     * Repositories
     * */
    private final ProfileRepository profileRepository;
    /*
     * Services
     * */
    private final UtilService utilService;
    private final UserService userService;
    private final ProfileStatusService profileStatusService;
    private final SenderService senderService;
    private final ProfileAccessService profileAccessService;
    private final PermissionService permissionService;

    @Transactional
    public ProfileResponse createProfile(HttpServletRequest request, ProfileRequest profileRequest) {
        Users userLogged;
        if (profileRequest.getCreateBy() == null) {
            userLogged = (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue());
        } else {
            Profile createBy = this.findProfileById(profileRequest.getCreateBy());
            userLogged = createBy.getUser();
        }

        Profile profile = new Profile();

        profile.setUser(userService.createFirstTimeUser(profileRequest.getEmail(), userLogged));
        profile.setProfileStatus(profileStatusService.findProfileStatusById(profileRequest.getStatusId()));
        profile.setFirstName(profileRequest.getFirstName());
        profile.setMiddleName(profileRequest.getMiddleName());
        profile.setLastName(profileRequest.getLastName());
        profile.setMaidenName(profileRequest.getMaidenName());
        profile.setFullName(profileRequest.getFullName());
        profile.setImageFile(profileRequest.getImageFile());
        profile.setBirthdate(profileRequest.getBirthdate());
        profile.setPhoneNumber(profileRequest.getPhoneNumber());
        profile.setMobileAccess(profileRequest.isMobileAccess());
        profile.setHiredDate(profileRequest.getHireddate());
        profile.setGender(profileRequest.getGender());
        updateWorkPositionCategory(profile, profileRequest.getWorkPositionCategory());
        updateWorkPosition(profile, profileRequest.getWorkPosition());
        updateStoreInfo(profile, profileRequest.getStore());
        updateCostCenter(profile, profileRequest.getCostCenter());

        if (profileRequest.getApprovalManagerProfileId() != null) {
            profile.setApprovalManagerProfile(profileRepository.findById(profileRequest.getApprovalManagerProfileId())
                    .orElse(null));
        }

        Map<String, Object> fieldValues = new HashMap<>();
        fieldValues.put(ProfileFieldValuesEnum.GENDER.getValue(), profileRequest.getGender());
        fieldValues.put(ProfileFieldValuesEnum.CIVILSTATUS.getValue(), profileRequest.getCivilStatus());

        fieldValues.putAll(profileRequest.getFields());

        profile.setFieldValues(fieldValues);

        profileRepository.save(profile);
        String password = utilService.encodePassword(profileRequest.getPassword());
        List<ModPermAuthObject> permissions = permissionService.findPermissionRoleByProfile(profile)
                .stream()
                .map(ModPermAuthObject::new)
                .toList();
        profile.setAuthorizationObject(new AuthorizationObject(permissions));
        profile.getUser().setPassword(password);
        profile.getUser().setFirstName(profileRequest.getFirstName());
        profile.getUser().setLastName(profileRequest.getLastName());
        profile.getUser().setPersonalIdType(personalIdTypeService.findPersonalIdTypeById(profileRequest.getPersonalIdType()));

        profile.getUser().setPersonalId(profileRequest.getPersonalId());
        userService.updateInfoUser(profile.getUser());
        ProfileResponse response = new ProfileResponse(profile);
        response.setAuthorizationObject(new ProfAuthObj(profile));
        //this.sendActivationEmail(profile, password);
        return response;
    }

    private boolean isNotEmpty(String value) {
        return value != null && !value.isEmpty();
    }

    public Profile findProfileById(Long profileId) {
        return this.checkOptionalEmpty(profileRepository.findById(profileId));
    }

    public ProfileResponse findProfileResponseById(Long profileId) {
        return new ProfileResponse(this.findProfileById(profileId));
    }

    public Profile checkOptionalEmpty(Optional<Profile> optional) {
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.C01USER01);
        }
        return optional.get();
    }

    public Page<ProfileResponse> findAllProfilesWithPagination(FilterRequest filterRequest, FilterProfile filterProfile) {
        Pageable pageable = utilService.createPageAndSort(filterRequest);
        return profileRepository.findAllProfileIdsWithPaginationAndFilters(filterProfile, pageable)
                .map(ProfileResponse::new);
    }

    @Transactional(readOnly = true)
    public Page<ProfilesRespNotiResponse> findAllProfilesForEzIdWithPagination(
        FilterRequest filterRequest,
        FilterProfile filterProfile) {

        Pageable pageable = utilService.createPageAndSort(filterRequest);

        return this.profileRepository.findAllProfileForEzIdWithPaginationAndFilters(
            filterProfile,
            pageable).map(ProfilesRespNotiResponse::new);
    }

    @Transactional
    public ProfileResponse updateProfileByProfileId(Long profileId, UpdProfileRequest profileRequest, HttpServletRequest request) {
        Users userLogged = (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue());
        Profile profile = this.findProfileById(profileId);
        boolean updated = false;

        updated |= updateEmail(profile, profileRequest.getEmail(), userLogged);
        updated |= updateBasicInfo(profile, profileRequest);
        updated |= updateWorkPositionCategory(profile, profileRequest.getWorkPositionCategory());
        updated |= updateWorkPosition(profile, profileRequest.getWorkPosition());
        updated |= updateStoreInfo(profile, profileRequest.getStore());
        updated |= updateCostCenter(profile, profileRequest.getCostCenter());

        Map<String, Object> fieldValues = extractFieldValues(profileRequest);
        if (!fieldValues.isEmpty()) {

            Map<String, Object> fv = new HashMap<>();

            if (profile.getFieldValues() != null) {
                fv.putAll(profile.getFieldValues());
            }

            fv.putAll(fieldValues);

            profile.setFieldValues(fv);
            updated = true;
        }

        if (profileRequest.getTerminations() != null) {
            profile.setTerminations(profileRequest.getTerminations());
            updated = true;
        }

        validUpdateApprovalManager(profile, profileRequest.getApprovalManagerProfileId());

        ProfileResponse response = new ProfileResponse(profile);
        this.validUpdateRoleProfile(profile, response, profileRequest.getRoleId());

        if (updated) {
            profileRepository.save(profile);
        }

        return response;
    }

    public void validUpdateApprovalManager(Profile profile, Long approvalManagerProfileId) {
        if (approvalManagerProfileId == null) {
            profile.setApprovalManagerProfile(null);
        } else if ((profile.getApprovalManagerProfile() == null) ||
                (!approvalManagerProfileId.equals(profile.getApprovalManagerProfile().getId()))) {
            profile.setApprovalManagerProfile(profileRepository.findById(approvalManagerProfileId)
                    .orElse(null));
        }
    }

    @Transactional
    public void validUpdateRoleProfile(Profile profile, ProfileResponse response, Long roleId) {
        if (roleId != null) {
            if (!profileAccessService.validateProfileAccess(profile, roleId)) {
                ProfileAccess profileAccess = profileAccessService.updateProfileAccess(profile, roleId);
                response.setRoleId(profileAccess.getRole().getId());
                response.setRoleName(profileAccess.getRole().getName());
                userService.cleanSession(profile.getUser());
            } else {
                Optional<ProfileAccess> optional = profileAccessService.findProfileAccessByProfile(profile);
                if (optional.isPresent()) {
                    response.setRoleId(optional.get().getRole().getId());
                    response.setRoleName(optional.get().getRole().getName());
                }
            }
            List<ModPermAuthObject> permissions = permissionService.findPermissionRoleByProfile(profile)
                    .stream()
                    .map(ModPermAuthObject::new)
                    .toList();
            profile.setAuthorizationObject(new AuthorizationObject(permissions));
            profileRepository.save(profile);
            response.setAuthorizationObject(
                    new ProfAuthObj(profile)
            );
        }
    }

    private boolean updateEmail(Profile profile, String newEmail, Users userLogged) {
        if (newEmail != null && !newEmail.equals(profile.getUser().getEmail())) {
            this.userService.validUpdateEmail(profile.getUser(), newEmail, userLogged);
            return true;
        }
        return false;
    }

    private boolean updateBasicInfo(Profile profile, UpdProfileRequest profileRequest) {
        boolean updated = false;

        updated |= updateField(profile::setFirstName, profile.getFirstName(), profileRequest.getFirstName());
        updated |= updateField(profile.getUser()::setFirstName, profile.getUser().getFirstName(), profileRequest.getFirstName());
        updated |= updateField(profile::setMiddleName, profile.getMiddleName(), profileRequest.getMiddleName());
        updated |= updateField(profile::setLastName, profile.getLastName(), profileRequest.getLastName());
        updated |= updateField(profile.getUser()::setLastName, profile.getUser().getLastName(), profileRequest.getLastName());
        updated |= updateField(profile::setMaidenName, profile.getMaidenName(), profileRequest.getMaidenName());
        updated |= updateField(profile::setFullName, profile.getFullName(), profileRequest.getFullName());
        updated |= updateField(profile::setBirthdate, profile.getBirthdate(), profileRequest.getBirthdate());
        updated |= updateField(profile::setPhoneNumber, profile.getPhoneNumber(), profileRequest.getPhoneNumber());
        updated |= updateField(profile::setMobileAccess, profile.isMobileAccess(), profileRequest.getMobileAccess());
        updated |= updateField(profile::setHiredDate, profile.getHiredDate(), profileRequest.getHireddate());
        updated |= updateField(profile::setGender, profile.getGender(), profileRequest.getGender());
        updated |= updateField(profile.getUser()::setPersonalId, profile.getUser().getPersonalId(), profileRequest.getPersonalId());

        return updated;
    }

    private <T> boolean updateField(Consumer<T> setter, T current, T newValue) {
        if (newValue != null && !newValue.equals(current)) {
            setter.accept(newValue);
            return true;
        }
        return false;
    }

    private boolean updateWorkPositionCategory(Profile profile, WorkPosCategoryRequest workPosCategoryRequest) {
        if (workPosCategoryRequest == null) return false;

        profile.setWorkPositionCategoryId(workPosCategoryRequest.getId());
        profile.setWorkPositionCategoryCode(workPosCategoryRequest.getCode());
        profile.setWorkPositionCategoryDenomination(workPosCategoryRequest.getDenomination());

        return true;
    }

    private boolean updateWorkPosition(Profile profile, WorkPositionRequest workPositionRequest) {
        if (workPositionRequest == null) return false;

        profile.setWorkPositionId(workPositionRequest.getId());
        profile.setWorkPositionCode(workPositionRequest.getCode());
        profile.setWorkPositionDenomination(workPositionRequest.getDenomination());
        profile.setGeographyStructIds(workPositionRequest.getGeographicStructure() != null ? workPositionRequest.getGeographicStructure().replaceAll("\\s+", "").replace("[", "").replace("]", "") : null);
        profile.setOrganizativeStructIds(workPositionRequest.getOrganizationalStructure() != null ? workPositionRequest.getOrganizationalStructure().replaceAll("\\s+", "").replace("[", "").replace("]", "") : null);
        return true;
    }

    private boolean updateStoreInfo(Profile profile, StoreRequest storeRequest) {
        if (storeRequest == null) return false;

        profile.setStoreId(storeRequest.getId());
        profile.setStoreCode(storeRequest.getCode());
        profile.setStoreDenomination(storeRequest.getDenomination());

        Map<String, Object> storeValues = Map.of(
                ProfileFieldValuesEnum.ZIPCODE.getValue(), storeRequest.getZipcode(),
                ProfileFieldValuesEnum.GEOREFERNCE.getValue(), (storeRequest.getGeofenceDistance() != null ? storeRequest.getGeofenceDistance() : ""),
                ProfileFieldValuesEnum.LATITUDE.getValue(), (storeRequest.getLatitude() != null ? storeRequest.getLatitude() : ""),
                ProfileFieldValuesEnum.LONGITUDE.getValue(), (storeRequest.getLongitude() != null ? storeRequest.getLongitude() : ""),
                ProfileFieldValuesEnum.COUNTRY.getValue(), storeRequest.getCountry(),
                ProfileFieldValuesEnum.STATE.getValue(), storeRequest.getState(),
                ProfileFieldValuesEnum.CITY.getValue(), storeRequest.getCity()
        );

        if (profile.getFieldValues() != null) {
            profile.getFieldValues().putAll(storeValues);
        } else {
            profile.setFieldValues(storeValues);
        }

        return true;
    }

    private boolean updateCostCenter(Profile profile, CostCenterRequest costCenterRequest) {
        if (costCenterRequest == null) return false;

        profile.setWorkPosCostCenterId(costCenterRequest.getId());
        profile.setWorkPosCostCenterCode(costCenterRequest.getCode());
        profile.setWorkPosCostCenterDenomination(costCenterRequest.getDenomination());

        return true;
    }

    private Map<String, Object> extractFieldValues(UpdProfileRequest profileRequest) {


        Map<String, Object> fieldValues = profileRequest.getFields() == null ? new HashMap<>() : profileRequest.getFields();

        if (profileRequest.getGender() != null) {
            fieldValues.put(ProfileFieldValuesEnum.GENDER.getValue(), profileRequest.getGender());
        }
        if (profileRequest.getCivilStatus() != null) {
            fieldValues.put(ProfileFieldValuesEnum.CIVILSTATUS.getValue(), profileRequest.getCivilStatus());
        }
        return fieldValues;
    }

    @Transactional
    public ProfileResponse updateProfileStatus(HttpServletRequest request, Long profileId, UpdstatusRequest updstatusRequest) {
        Users userLogged = (Users) request.getAttribute(ServAttributes.USER_LOGGED.getValue());
        Profile profile = this.findProfileById(profileId);
        if (!Objects.equals(profile.getProfileStatus().getId(), updstatusRequest.getStatusId())) {
            if (updstatusRequest.getStatusId().equals(ProfileStatusEnum.ACTIVE.getProfileStatusId()) &&
                (profile.getProfileStatus().getId().equals(ProfileStatusEnum.FIRED.getProfileStatusId()) ||
                 profile.getProfileStatus().getId().equals(ProfileStatusEnum.DRAFT.getProfileStatusId()))) {
                String password = UtilStaticService.generateRandomAccessPassword(8);
                profile.getUser().setPassword(new BCryptPasswordEncoder().encode(password));
                profile.getUser().setToken(null);
                profile.setMobileAccess(true);
                userService.updateInfoUser(profile.getUser());
                //this.sendActivationEmail(profile, password);
            } else if (updstatusRequest.getStatusId().equals(ProfileStatusEnum.DRAFT.getProfileStatusId())) {
                profile.setMobileAccess(false);
                profile.setTerminations((profile.getTerminations() != null ? profile.getTerminations() + 1L : 1L));
                profileRepository.save(profile);
            }
            profile.setProfileStatus(profileStatusService.findProfileStatusById(updstatusRequest.getStatusId()));
            profileRepository.save(profile);
            userService.updateUserStatus(profile.getUser(), UserStatusEnum.getValueByProfileStatusId(updstatusRequest.getStatusId()), userLogged);
        }
        return new ProfileResponse(profile);
    }

    public SuccessResponse validExistsEmail(Long profileId, String email) {
        userService.validExistsEmail(profileId, email);
        return new SuccessResponse(true);
    }

    @Transactional
    public SuccessResponse logoutProfiles(LogoutProfRequest logoutProfRequest) {
        profileRepository.logoutProfiles(logoutProfRequest.getProfileIds());
        return new SuccessResponse(true);
    }

    @Transactional
    public SuccessResponse updateByProfileImageId(Long profileId, FileRequest fileRequest) {
        Profile profile = this.findProfileById(profileId);
        profile.setImageFile(new FileDocument(fileRequest));
        this.profileRepository.save(profile);
        return new SuccessResponse(true);
    }

    @Transactional(readOnly = true)
    public List<ProfileForEmailProjection> findProfilesByIdsForEmail(
        List<Long> profileIds,
        List<ColumnTResponse> profileColumns,
        List<ColumnTResponse> workPosCatColumns,
        List<ColumnTResponse> costCenterColumns,
        List<ColumnTResponse> workPositionColumns,
        List<ColumnTResponse> storesColumns) {

        return this.profileRepository.findProfilesByIdsForEmail(
            profileIds,
            profileColumns,
            workPosCatColumns,
            costCenterColumns,
            workPositionColumns,
            storesColumns);
    }

    @Transactional(readOnly = true)
    public ProfilesListForRegisterInIntegration findProfilesByIdsForRegisterInIntegration(List<Long> profileIds) {
        return this.profileRepository.findProfilesByIdsForRegisterInIntegration(profileIds);
    }


    public void sendActivationEmail(Profile profile, String password) {
        senderService.sendEmailWithTemplate(profile.getUser().getEmail(), SubjectMessageEnum.ACTIVATION_ACCOUNT.getValue(),
                TemplateNamesEnum.ACTIVATION_ACCOUNT.getValue(), utilService.fillParamsEmailActivation(profile.getUser().getUsernameCode(), password));
    }

    @Transactional
    public ProfAuthObj findAuthObjectByProfileId(Long profileId) {
        Profile profile = this.findProfileById(profileId);
        List<ModPermAuthObject> permissions = permissionService.findPermissionRoleByProfile(profile)
                .stream()
                .map(ModPermAuthObject::new)
                .toList();
        profile.setAuthorizationObject(new AuthorizationObject(permissions));
        profileRepository.save(profile);
        return new ProfAuthObj(profile);
    }

    @Transactional
    public void assignVendorGroup(VendorGroupAssignmentsRequest vendorGroupAssignmentsRequest) {

        List<VendorGroupAssignmentDetailRequest> vendorGroupAssignments = vendorGroupAssignmentsRequest.getVendorGroupAssignments();

        vendorGroupAssignments.forEach(
            profileVendorGroup -> {
                Profile profile = this.findProfileById(profileVendorGroup.getMasterProfileId());

                profile.setVendorGroupCode(profileVendorGroup.getVendorGroupCode());

                profileRepository.save(profile);
            }
        );
    }

    public UsernameCodeResponse updProfileSendEmailByUsernameCodes(UsernameCodeRequest usernameCodeRequest) {
        List<Profile> profiles = this.profileRepository.findAllByUsernameCodes(usernameCodeRequest.getUsernameCodes());
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            executor.submit(() -> this.resetUserPasswordAndSendActivationEmail(profiles));
        } catch (Exception e) {
            log.error("error reset user password and send email: {}", e.getMessage());
        } finally {
            executor.shutdown();
        }
        return new UsernameCodeResponse(this.getUsernameCodesNotFound(usernameCodeRequest.getUsernameCodes(), profiles));
    }

    private List<String> getUsernameCodesNotFound(List<String> inputCodes, List<Profile> profiles) {
        Set<String> foundCodes = profiles.stream()
                .map(p -> {
                    Users user = p.getUser();
                    return user != null ? user.getUsernameCode() : null;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        return inputCodes.stream()
                .filter(code -> !foundCodes.contains(code))
                .toList();
    }

    private void resetUserPasswordAndSendActivationEmail(List<Profile> profiles){
        for (Profile profile : profiles) {
            String password = UtilStaticService.generateRandomAccessPassword(8);
            Users users = profile.getUser();
            users.setPassword(new BCryptPasswordEncoder().encode(password));
            users.setToken(null);
            users.setMobileToken(null);
            userService.updateInfoUser(profile.getUser());
            this.sendActivationEmail(profile, password);
            log.info("send email profile: {}", users.getUsernameCode());
        }
    }

    @Transactional
    public Profile updateProfile(Profile profile, UpdProfileSyncRequest profileRequest) {
        this.updateProfileBasic(profile, profileRequest);
        this.validFillProfileWorkPosition(profile, profileRequest.getWorkPosition());
        this.validFillProfileWorkPositionCategory(profile, profileRequest.getWorkPositionCategory());
        this.validFillProfileStore(profile, profileRequest.getStore());
        this.validFillProfileCompTab(profile, profileRequest.getCompTab());
        this.validFillProfileCompCategory(profile, profileRequest.getCompCategory());
        this.validFillProfileGeographyStruct(profile, profileRequest.getGeographyStructIds(), profileRequest.getGeographyStructNames());
        this.validFillProfileOrganizativeStruct(profile, profileRequest.getOrganizativeStructIds(), profileRequest.getOrganizativeStructNames());

        profileRepository.save(profile);
        return profile;
    }

    private void updateProfileBasic(Profile profile, UpdProfileSyncRequest profileRequest) {
        profile.setFullName(profileRequest.getFullName());
        profile.setPhoneNumber(profileRequest.getPhoneNumber());
        profile.setHiredDate(profileRequest.getHiredDate());
        profile.setMobileAccess(profileRequest.isMobileAccess());
        profile.setGender(profileRequest.getGender());
        profile.setBirthdate(profileRequest.getBirthdate());
    }

    @Transactional
    public void validFillProfileWorkPosition(Profile profile, WorkPosRequest workPosRequest) {
        /*Work Position*/
        if (workPosRequest != null) {
            profile.setWorkPositionId(workPosRequest.getId());
            profile.setWorkPositionCode(workPosRequest.getCode());
            profile.setWorkCenter(workPosRequest.getWorkCenter());
            profile.setWorkPositionDenomination(workPosRequest.getDenomination());
            profile.setWorkPosApprobalManagerId(workPosRequest.getApprovalManagerId());
            this.validFillProfileWorkPosCostCenter(profile, workPosRequest.getCostCenter());
        }
    }

    @Transactional
    public void validFillProfileWorkPositionCategory(Profile profile, SimplyEntityRequest workPosCatReq) {
        if (workPosCatReq != null) {
            profile.setWorkPositionCategoryId(workPosCatReq.getId());
            profile.setWorkPositionCategoryCode(workPosCatReq.getCode());
            profile.setWorkPositionCategoryDenomination(workPosCatReq.getDenomination());
        }
    }

    @Transactional
    public void validFillProfileWorkPosCostCenter(Profile profile, SimplyEntityRequest workPosCostCenterRequest) {
        if (workPosCostCenterRequest != null) {
            profile.setWorkPosCostCenterId(workPosCostCenterRequest.getId());
            profile.setWorkPosCostCenterCode(workPosCostCenterRequest.getCode());
            profile.setWorkPosCostCenterDenomination(workPosCostCenterRequest.getDenomination());
        }
    }

    @Transactional
    public void validFillProfileStoreCostCenter(Profile profile, SimplyEntityRequest storeCostCenterRequest) {
        if (storeCostCenterRequest != null) {
            profile.setStoreCostCenterId(storeCostCenterRequest.getId());
            profile.setStoreCostCenterCode(storeCostCenterRequest.getCode());
            profile.setStoreCostCenterDenomination(storeCostCenterRequest.getDenomination());
        }
    }

    @Transactional
    public void validFillProfileStore(Profile profile, StoreSyncRequest storeRequest) {
        if (storeRequest != null) {
            profile.setStoreId(storeRequest.getId() == null ? null : storeRequest.getId());
            profile.setStoreCode(storeRequest.getCode() == null ? null : storeRequest.getCode());
            profile.setStoreDenomination(storeRequest.getDenomination() == null ? null : storeRequest.getDenomination());
            this.validFillProfileStoreCostCenter(profile, storeRequest.getCostCenter());
        }
    }

    @Transactional
    public void validFillProfileCompTab(Profile profile, SimplyEntityRequest compTabRequest) {
        if (compTabRequest != null) {
            profile.setCompTabId(compTabRequest.getId());
            profile.setCompTabCode(compTabRequest.getCode());
            profile.setCompTabDenomination(compTabRequest.getDenomination());
        }
    }

    @Transactional
    public void validFillProfileCompCategory(Profile profile, SimplyEntityRequest compCategoryRequest) {
        if (compCategoryRequest != null) {
            profile.setCompCategoryId(compCategoryRequest.getId());
            profile.setCompCategoryCode(compCategoryRequest.getCode());
            profile.setCompCategoryDenomination(compCategoryRequest.getDenomination());
        }
    }

    @Transactional
    public void validFillProfileGeographyStruct(Profile profile, String geographyStructIds, String geographyStructNames) {
        if (geographyStructIds != null) {
            profile.setGeographyStructIds(geographyStructIds.replaceAll("\\s+", "").replace("[", "").replace("]", ""));
            profile.setGeographyStructNames(geographyStructNames);
        }
    }

    @Transactional
    public void validFillProfileOrganizativeStruct(Profile profile, String organizativeStructIds, String organizativeStructNames) {
        if (organizativeStructIds != null) {
            profile.setOrganizativeStructIds(organizativeStructIds);
            profile.setOrganizativeStructNames(organizativeStructNames);
        }
    }

    public void validUpdateHumanCapitalManager(Profile profile, Long humanCapitalManagerProfileId) {
        if (humanCapitalManagerProfileId == null) {
            profile.setHumanCapitalManager(null);
        } else if ((profile.getHumanCapitalManager() == null) ||
                (!humanCapitalManagerProfileId.equals(profile.getHumanCapitalManager().getId()))) {
            profile.setHumanCapitalManager(this.findProfileById(humanCapitalManagerProfileId));
        }
    }

    @Transactional
    public void approvalManagerAssignments(UpdProfApprovalManager updProfApprovalManager) {
        Profile approvalManager = this.findProfileById(updProfApprovalManager.getApprovalManagerProfileId());
        profileRepository.updateApprovalManagerByMasterProfileId(approvalManager, updProfApprovalManager.getProfileIds());
    }

    @Transactional
    public void humanCapitalManagerAssignments(UpdProfHumanCapitalManager updProfHumanCapitalManager) {
        Profile approvalManager = this.findProfileById(updProfHumanCapitalManager.getHumanCapitalManagerProfileId());
        profileRepository.updateHumanCapitalManagerByMasterProfileId(approvalManager, updProfHumanCapitalManager.getProfileIds());
    }

    @Transactional
    public SuccessResponse updateStatus(Long profileId, UpdStatusObj updStatusObj) {
        Profile profile = this.findProfileById(profileId);
        profile.setProfileStatus(profileStatusService.findProfileStatusById(updStatusObj.getStatusId()));
        profile.setTerminations(profile.getTerminations() + 1L);
        profileRepository.save(profile);
        return new SuccessResponse(true);
    }

    public void assignGroupsForProfiles(GroupAssignRequest assignGroupRequest) {
        profileRepository.assignGroupForProfiles(assignGroupRequest.getGroupId(), assignGroupRequest.getProfileIds());
    }

    public void unassignGroupsForProfiles(GroupAssignRequest unassignGroupRequest) {
        if (unassignGroupRequest.isDeletedAllProfiles()) {
            profileRepository.unassignGroupForProfiles(unassignGroupRequest.getGroupId());
        } else {
            profileRepository.unassignGroupForProfilesList(unassignGroupRequest.getGroupId(), unassignGroupRequest.getDeletedProfileIds());
        }
    }
}