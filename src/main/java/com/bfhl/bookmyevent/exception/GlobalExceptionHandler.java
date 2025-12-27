package com.bfhl.bookmyevent.exception;

import com.bfhl.bookmyevent.exception.user.EmailAlreadyExistsException;
import com.bfhl.bookmyevent.exception.user.EmailNotFoundException;
import com.bfhl.bookmyevent.exception.user.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiError> handleUserNotFound(UserNotFoundException ex) {
        HttpStatus httpStatus = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ApiError> handleEmailAlreadyExists(EmailAlreadyExistsException ex) {
        HttpStatus httpStatus = HttpStatus.CONFLICT;
                return ResponseEntity.status(httpStatus)
                        .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(EmailNotFoundException.class)
    public ResponseEntity<ApiError> handleEmailNotFound(EmailNotFoundException ex) {
        HttpStatus httpStatus = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

}
