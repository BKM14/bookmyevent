package com.bfhl.bookmyevent.exception;

import com.bfhl.bookmyevent.exception.user.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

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

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleDataIntegrityViolation(
            DataIntegrityViolationException ex
    ) {
        String message = "Duplicate value";

        if (ex.getMostSpecificCause() != null) {
            String cause = ex.getMostSpecificCause().getMessage();

            if (cause.contains("users_email_key") || cause.contains("email")) {
                message = "Email already exists";
            } else if (cause.contains("users_mobile_key") || cause.contains("mobile")) {
                message = "Mobile number already exists";
            }
        }

        return Map.of(
                "error", "CONFLICT",
                "message", message
        );
    }

    @ExceptionHandler(MobileAlreadyExistsException.class)
    public ResponseEntity<ApiError> handleMobileAlreadyExists(MobileAlreadyExistsException ex) {
        HttpStatus httpStatus = HttpStatus.CONFLICT;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(VenueNotFoundException.class)
    public ResponseEntity<ApiError> handleVenueNotFound(VenueNotFoundException ex) {
        HttpStatus httpStatus = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(AuditoriumNotFoundException.class)
    public ResponseEntity<ApiError> handleAuditoriumNotFound(AuditoriumNotFoundException ex) {
        HttpStatus httpStatus = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

}
