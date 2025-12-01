package co.com.flexiespumas.erp.interceptors.validators;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import co.com.flexiespumas.erp.annotations.PermissionVerify;
import co.com.flexiespumas.erp.annotations.SuperAIngress;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.utils.MethodEnum;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.enums.utils.TokenAttributeEnum;
import co.com.flexiespumas.erp.exceptions.ForbiddenException;
import co.com.flexiespumas.erp.exceptions.UnauthorizedException;
import co.com.flexiespumas.erp.objects.utils.ValidUserToken;
import co.com.flexiespumas.erp.responses.users.ModPermTypeResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.services.access.ValidAccessService;
import co.com.flexiespumas.erp.services.user.PermissionService;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InterceptorValidator {

    private final ValidAccessService validAccessService;

    private final PermissionService permissionService;

    public String validGetAccessTokenSession(HttpServletRequest request) {
        String authorization = request.getHeader(ServAttributes.AUTHORIZATION.getValue());
        if (authorization == null) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC09);
        }
        String token = authorization.split(" ")[1];

        if (token.isEmpty()) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC09);
        }
        return token;
    }


    /*Metodo que se encarga de validar si el token llego correctamente y se encuentra asociado al usuario*/
    public ValidUserToken validateTokenAndUser(HttpServletRequest request) {

        String token = this.validGetAccessTokenSession(request);
        Long userTypeId = validAccessService.decodeLongJwt(token, TokenAttributeEnum.USER_TYPE_ID.getValue());
        String email = validAccessService.decodeJwt(token, TokenAttributeEnum.EMAIL.getValue());
        ValidUserToken valid = new ValidUserToken(userTypeId, token);
        validAccessService.validateUser(valid, email);
        return valid;
    }

    /*Metodo que se encarga de validar si el token llego correctamente y se encuentra asociado al usuario*/
    public boolean validateTokenAndExternalUser(HttpServletRequest request) {
        String token = this.validGetAccessTokenSession(request);
        return validAccessService.validateExternalUser(validAccessService.decodeJwt(token, "username"), token);
    }

    /*Metodo para buscar y validar los permisos que se llegan desde los interceptores para saber que tipo de permiso tiene
     * y si pertenece a el modulo que se esta requiriendo
     * */
    public boolean findPermissions(ValidUserToken userToken, String moduleName, String method, PermissionVerify permissionVerify) {
        List<ModPermTypeResponse> permissionsList = permissionService.fillModulesAndPermissionsByUserIdAndUserTypeId(
                (userToken.getUser() != null ? userToken.getUser().getId() : userToken.getMasterUser().getId()),
                userToken.getUserTypeId()
        );
        String permission = MethodEnum.getValueMthod(method);
        if (permissionVerify != null) {
            permission = (permissionVerify.value().isEmpty() ? permissionVerify.enumValue().getValue() : permissionVerify.value());
        }

        if (permissionsList.isEmpty() ||
            !validAccessService.validAccessForModuleAndPermission(permissionsList, moduleName, permission)) {
            throw new UnauthorizedException(new ErrorResponse(ExceptionCodeEnum.S01GNRC13));
        }

        return true;
    }

    public void validateSuperAdmin(SuperAIngress superAIngress, HttpServletRequest request, boolean superadmin) {
        if (superAIngress != null && !request.getMethod().equals(MethodEnum.GET.getMethod()) &&
            !superadmin) {
            throw new ForbiddenException(new ErrorResponse(ExceptionCodeEnum.S01GNRC17));
        }
    }

    public boolean validateScheduled(HttpServletRequest request) {
        try {
            String token = this.validGetAccessTokenSession(request);
            return validAccessService.decodeBooleanJwt(token, TokenAttributeEnum.SCHEDULED.getValue());
        } catch (Exception e) {
            return false;
        }
    }

}
