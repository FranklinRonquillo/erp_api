package co.com.flexiespumas.erp.interceptors;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import co.com.flexiespumas.erp.annotations.ExternalIngress;
import co.com.flexiespumas.erp.annotations.ModuleVerify;
import co.com.flexiespumas.erp.annotations.PermissionVerify;
import co.com.flexiespumas.erp.annotations.PublicIngress;
import co.com.flexiespumas.erp.annotations.SuperAIngress;
import co.com.flexiespumas.erp.enums.utils.PublicPath;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.interceptors.validators.InterceptorValidator;
import co.com.flexiespumas.erp.objects.utils.ValidUserToken;


@Component
@RequiredArgsConstructor
public class GenericInterceptor implements HandlerInterceptor {

    /*
     * Validators
     * */
    private final InterceptorValidator interceptorValidator;

    /*Interceptor PreHandle que filtra las solicitudes antes que ingresen a la api
     * este interceptor es usado para el modulo de usuario
     * se encarga de validar el token que llega en las rutas que contengan ciertos parametros
     * y que el token se encuentre valido y sea el mismo asociado al usuario
     * */
    @Override
    public boolean preHandle(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler) {
        if (handler instanceof HandlerMethod handlerMethod) {
            if (this.getExternalIngress(handlerMethod)) {
                return this.validExternalAccess(request);
            } else {
                return this.validInternalAccess(request, handlerMethod);
            }
        }
        return true;
    }

    private boolean validInternalAccess(HttpServletRequest request, HandlerMethod handlerMethod) {
        if (PublicPath.containValue(request.getServletPath()) || this.getPublicIngress(handlerMethod) != null) {
            return true;
        }

        if (interceptorValidator.validateScheduled(request)) {
            return true;
        }

        ValidUserToken userToken = interceptorValidator.validateTokenAndUser(request);
        if (userToken.getMasterUser() != null) {
            request.setAttribute(ServAttributes.USER_LOGGED.getValue(), userToken.getMasterUser());
        } else {
            request.setAttribute(ServAttributes.USER_LOGGED.getValue(), userToken.getUser());
        }

        if (userToken.isMobile()) {
            return true;
        }
        SuperAIngress superAIngress = this.getSuperAIngressVerify(handlerMethod);
        interceptorValidator.validateSuperAdmin(superAIngress, request, userToken.isSuperAdmin());

        if (userToken.isSuperAdmin()) {
            return true;
        }

        ModuleVerify module = this.getModuleVerify(handlerMethod);
        PermissionVerify permission = this.getPermissionVerify(handlerMethod);
        if (module != null) {
            return interceptorValidator.findPermissions(userToken,
                    (module.value().isEmpty() ? module.enumValue().getValue() : module.value()),
                    request.getMethod(), permission);
        }

        /*Valida la ruta*/
        String verifyPath = String.valueOf(request.getServletPath().split("/")[1]);

        return interceptorValidator.findPermissions(userToken, verifyPath, request.getMethod(), permission);
    }

    private boolean validExternalAccess(HttpServletRequest request) {
        return interceptorValidator.validateTokenAndExternalUser(request);
    }

    private ModuleVerify getModuleVerify(HandlerMethod handlerMethod) {

        /*Valida si el metodo tiene permiso*/
        if (handlerMethod.getMethod().getAnnotation(ModuleVerify.class) != null) {
            return handlerMethod.getMethod().getAnnotation(ModuleVerify.class);
        } else {
            /*Valida si el valor del controlador de tiene permiso*/
            return handlerMethod.getBean().getClass().getAnnotation(ModuleVerify.class);
        }
    }

    private PublicIngress getPublicIngress(HandlerMethod handlerMethod) {

        /*Valida si el metodo utilizado es publico*/
        if (handlerMethod.getMethod().getAnnotation(PublicIngress.class) != null) {
            return handlerMethod.getMethod().getAnnotation(PublicIngress.class);
        } else {
            /*Valida si el controlador esta publico*/
            return handlerMethod.getBean().getClass().getAnnotation(PublicIngress.class);
        }
    }

    private PermissionVerify getPermissionVerify(HandlerMethod handlerMethod) {
        /*Valida si el valor del controlador de tiene permiso*/
        if (handlerMethod.getBean().getClass().getAnnotation(PermissionVerify.class) != null) {
            return handlerMethod.getBean().getClass().getAnnotation(PermissionVerify.class);
        } else {
            /*Valida si el metodo tiene permiso*/
            return handlerMethod.getMethod().getAnnotation(PermissionVerify.class);
        }
    }

    private SuperAIngress getSuperAIngressVerify(HandlerMethod handlerMethod) {
        /*Valida si el valor del controlador de tiene permiso*/
        if (handlerMethod.getBean().getClass().getAnnotation(PermissionVerify.class) != null) {
            return handlerMethod.getBean().getClass().getAnnotation(SuperAIngress.class);
        } else {
            /*Valida si el metodo tiene permiso*/
            return handlerMethod.getMethod().getAnnotation(SuperAIngress.class);
        }
    }

    private boolean getExternalIngress(HandlerMethod handlerMethod) {
        return (handlerMethod.getBean().getClass().getAnnotation(ExternalIngress.class) != null ||
                handlerMethod.getMethod().getAnnotation(ExternalIngress.class) != null);
    }

}
