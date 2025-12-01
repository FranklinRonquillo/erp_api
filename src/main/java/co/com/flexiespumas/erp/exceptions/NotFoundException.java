package co.com.flexiespumas.erp.exceptions;

import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;

public class NotFoundException extends RuntimeException {

    private final ErrorResponse errorResponse;

    public NotFoundException(ErrorResponse errorResponse) {
        super(errorResponse != null ? errorResponse.toString() : null);
        this.errorResponse = errorResponse;
    }

    public ErrorResponse getErrorResponse() {
        return errorResponse;
    }

    
    public NotFoundException(ExceptionCodeEnum exceptionCodeEnum) {
        this.errorResponse = new ErrorResponse(exceptionCodeEnum);
    }
    
    public NotFoundException(ExceptionCodeEnum exceptionCodeEnum, Long id) {
        this.errorResponse = new ErrorResponse(exceptionCodeEnum, id);
    }
}
