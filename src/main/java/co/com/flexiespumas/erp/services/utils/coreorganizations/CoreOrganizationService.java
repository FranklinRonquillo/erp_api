package co.com.flexiespumas.erp.services.utils.coreorganizations;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.enums.events.TypeEventEnum;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.objects.profiles.AuthObject;
import co.com.flexiespumas.erp.objects.profiles.UpdStatusObj;
import co.com.flexiespumas.erp.services.utils.EventBridgeService;
import co.com.flexiespumas.erp.services.utils.ExternalServiceRequest;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CoreOrganizationService {
    /*
     * Environment
     * */
    @Value("${spring.service.app.core.organizations}")
    private String appCoreOrganizationUrl;

    /*
     * Services
     * */
    private final ExternalServiceRequest externalServiceRequest;
    private final EventBridgeService eventBridgeService;

    /*
     * Profiles
     * */
    public void updateProfileStatus(HttpServletRequest request, Profile profile) {
        externalServiceRequest.patchRestClient(
                appCoreOrganizationUrl + "/profiles/" + profile.getId() + "/status",
                new UpdStatusObj(profile.getProfileStatus().getId()),
                request.getHeader(ServAttributes.AUTHORIZATION.getValue()),
                ExceptionCodeEnum.N01GNRC04, new ParameterizedTypeReference<>() {
                });
    }

    /*
     * Se actualiza el servicio con los nuevos permisos
     * */
    public void updateAuthorizationObject(Profile profile) {
        eventBridgeService.publishEventAuthId(new AuthObject(profile),
                TypeEventEnum.UPDATE_AUTHORIZATION_OBJECT_PROFILE.getTypeEvent(), profile.getId());
    }

    /*
     * Validar la existencia de una estructura organizacional
     */
    public void validOrgEntityDetails(HttpServletRequest request, String structIds) {
        externalServiceRequest.getRestClient(
                appCoreOrganizationUrl + "/organization-entity-details/valid-existence-structure?structIds=" + structIds,
                request.getHeader(ServAttributes.AUTHORIZATION.getValue()),
                ExceptionCodeEnum.N01GNRC05, new ParameterizedTypeReference<>() {
                });
    }

    /*
     * Validar la existencia de una lista de stores
     */
    public void validStores(HttpServletRequest request, List<Long> storesIds) {
        String stores = storesIds.toString().replace("[", "").replace("]", "");

        externalServiceRequest.getRestClient(
                appCoreOrganizationUrl + "/stores/validate-existence?storesIds=" + stores,
                request.getHeader(ServAttributes.AUTHORIZATION.getValue()),
                ExceptionCodeEnum.N01GNRC05, new ParameterizedTypeReference<>() {
                });
    }

    /*
     * Validar la existencia de una lista de workPositionCategories
     */
    public void validWorkPositionCategories(HttpServletRequest request, List<Long> workPosCatIds) {
        String workPosCategories = workPosCatIds.toString().replace("[", "").replace("]", "");

        externalServiceRequest.getRestClient(
                appCoreOrganizationUrl + "/work-position-categories/validate-existence?workPosCatIds=" + workPosCategories,
                request.getHeader(ServAttributes.AUTHORIZATION.getValue()),
                ExceptionCodeEnum.N01GNRC05, new ParameterizedTypeReference<>() {
                });
    }

    /*
     * Validar la existencia de una lista de workPositions
     */
    public void validWorkPositions(HttpServletRequest request, List<Long> workPositionsIds) {
        String workPositions = workPositionsIds.toString().replace("[", "").replace("]", "");

        externalServiceRequest.getRestClient(
                appCoreOrganizationUrl + "/work-positions/validate-existence?workPositionsIds=" + workPositions,
                request.getHeader(ServAttributes.AUTHORIZATION.getValue()),
                ExceptionCodeEnum.N01GNRC05, new ParameterizedTypeReference<>() {
                });
    }
}