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
public class BadRequestException extends RuntimeException {

    private final transient ErrorResponse errorResponse;

    public BadRequestException(ExceptionCodeEnum exceptionCodeEnum) {
        this.errorResponse = new ErrorResponse(exceptionCodeEnum);
    }

    public BadRequestException(OtherExceptionEnum exceptionCodeEnum) {
        this.errorResponse = new ErrorResponse(exceptionCodeEnum);
    }

    public BadRequestException(ExceptionCodeEnum exceptionCodeEnum, Long id) {
        this.errorResponse = new ErrorResponse(exceptionCodeEnum, id);
    }

    public BadRequestException(ExceptionCodeEnum exceptionCodeEnum, String keyword) {
        this.errorResponse = new ErrorResponse(exceptionCodeEnum, keyword);
    }

}