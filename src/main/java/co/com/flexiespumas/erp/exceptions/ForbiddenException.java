package co.com.flexiespumas.erp.exceptions;

import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.exceptions.OtherExceptionEnum;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ForbiddenException extends RuntimeException {
    private final transient ErrorResponse errorResponse;

    public ForbiddenException(ExceptionCodeEnum exceptionCodeEnum) {
        this.errorResponse = new ErrorResponse(exceptionCodeEnum);
    }

    public ForbiddenException(OtherExceptionEnum otherExceptionEnum) {
        this.errorResponse = new ErrorResponse(otherExceptionEnum);
    }
}
