package co.com.flexiespumas.erp.validations;

import co.com.flexiespumas.erp.annotations.ValidIntegrationRequest;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.integrations.IntegrationRegisterTypesEnum;
import co.com.flexiespumas.erp.enums.utils.RegexEnum;
import co.com.flexiespumas.erp.request.integrations.IntegrationRequest;
import co.com.flexiespumas.erp.services.UtilService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class IntegrationRequestValidator implements ConstraintValidator<ValidIntegrationRequest, IntegrationRequest> {

    private final UtilService utilService;

    @Override
    public boolean isValid(IntegrationRequest request, ConstraintValidatorContext context) {
        if (request == null) {
            return false;
        }
        if (request.getRegisterTypeId() == null) {
            return false;
        }

        context.disableDefaultConstraintViolation();

        if (request.getRegisterTypeId().equals(IntegrationRegisterTypesEnum.AUTOMATIC.getIntegRegTypeId())) {
            // AUTOMATIC
            return this.validateAutomatic(request, context);
        } else if (request.getRegisterTypeId().equals(IntegrationRegisterTypesEnum.MANUAL.getIntegRegTypeId())) {
            // MANUAL
            return this.validateManual(request, context);
        } else {
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT02.getMessage())
                    .addPropertyNode("registerTypeId").addConstraintViolation();
        }
        return false;
    }

    private boolean validateManual(IntegrationRequest request, ConstraintValidatorContext context) {
        boolean isValid = true;
        
        if (request.getIsExternal() != null) {

            isValid = this.validateNotificationProfile(request, context);
            
            if (Boolean.FALSE.equals(request.getIsExternal())) {
                isValid = this.validateResponsibleId(request, context);
            }

            if (Boolean.TRUE.equals(request.getIsExternal())) {
                isValid = this.validateExternalFields(request, context);
            }
        }
        return isValid;
    }

    private boolean validateNotificationProfile(IntegrationRequest request, ConstraintValidatorContext context) {
        if (request.getNotificationsProfileId() == null) {
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT15.getMessage())
                    .addPropertyNode("notificationsProfileId").addConstraintViolation();
            return false;
        }
        return true;
    }

    private boolean validateResponsibleId(IntegrationRequest request, ConstraintValidatorContext context) {
        if (request.getResponsibleId() == null) {
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT04.getMessage())
                    .addPropertyNode("responsibleId").addConstraintViolation();
            return false;
        }
        return true;
    }

    private boolean validateExternalFields(IntegrationRequest request, ConstraintValidatorContext context) {
        boolean isValid = true;
        if (this.isBlank(request.getExternalNames())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT05.getMessage())
                    .addPropertyNode("externalNames").addConstraintViolation();
        }
        if (this.isBlank(request.getExternalSurnames())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT06.getMessage())
                    .addPropertyNode("externalSurnames").addConstraintViolation();
        }
        if (request.getExternalPhone() == null) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT07.getMessage())
                    .addPropertyNode("externalPhone").addConstraintViolation();
        }
        if (this.isBlank(request.getExternalEmail())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT08.getMessage())
                    .addPropertyNode("externalEmail").addConstraintViolation();
        } else {
            if (!this.utilService.validatePattern(request.getExternalEmail(), RegexEnum.EMAIL_REGEX.getValue())) {
                isValid = false;
                context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT16.getMessage())
                        .addPropertyNode("externalEmail").addConstraintViolation();
            }
        }
        return isValid;
    }

    private boolean validateAutomatic(IntegrationRequest request, ConstraintValidatorContext context) {
        boolean isValid = true;

        if(request.getPlatformId() == null) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT24.getMessage())
                    .addPropertyNode("platformId").addConstraintViolation();
        }
        
        if (this.isBlank(request.getUsername())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT09.getMessage())
                    .addPropertyNode("username").addConstraintViolation();
        } else if(request.getUsername().length() > 255) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT30.getMessage())
                    .addPropertyNode("username").addConstraintViolation();
        }

        if (this.isBlank(request.getPassword())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT27.getMessage())
                    .addPropertyNode("password").addConstraintViolation();
        } else if(request.getPassword().length() > 255) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT31.getMessage())
                    .addPropertyNode("password").addConstraintViolation();
        }

        if (this.isBlank(request.getEndpointLogIn())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT28.getMessage())
                    .addPropertyNode("endpointLogIn").addConstraintViolation();
        } else if(request.getEndpointLogIn().length() > 255) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT32.getMessage())
                    .addPropertyNode("endpointLogIn").addConstraintViolation();
        } else if(!this.utilService.validatePattern(request.getEndpointLogIn(), RegexEnum.URL_REGEX.getValue())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT29.getMessage())
                    .addPropertyNode("endpointLogIn").addConstraintViolation();
        }

        if (this.isBlank(request.getEndpoint())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT10.getMessage())
                    .addPropertyNode("endpoint").addConstraintViolation();
        } else if(request.getEndpoint().length() > 255) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT18.getMessage())
                    .addPropertyNode("endpoint").addConstraintViolation();
        } else if(!this.utilService.validatePattern(request.getEndpoint(), RegexEnum.URL_REGEX.getValue())) {
            isValid = false;
            context.buildConstraintViolationWithTemplate(ExceptionCodeEnum.C01PLATT19.getMessage())
                    .addPropertyNode("endpoint").addConstraintViolation();
        }

        return isValid;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}