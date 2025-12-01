package co.com.flexiespumas.erp.annotations;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import co.com.flexiespumas.erp.enums.utils.PermissionTypeEnum;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface PermissionVerify {
    String value() default "";

    PermissionTypeEnum enumValue() default PermissionTypeEnum.EMPTY;
}
