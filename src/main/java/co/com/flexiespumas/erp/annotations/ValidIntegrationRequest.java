package co.com.flexiespumas.erp.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import co.com.flexiespumas.erp.validations.IntegrationRequestValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = IntegrationRequestValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidIntegrationRequest {

    String message() default "Invalid IntegrationRequest";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}