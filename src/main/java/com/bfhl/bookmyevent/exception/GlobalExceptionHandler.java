package com.bfhl.bookmyevent.exception;

import com.bfhl.bookmyevent.exception.auditorium.*;
import com.bfhl.bookmyevent.exception.event.*;
import com.bfhl.bookmyevent.exception.seat.*;
import com.bfhl.bookmyevent.exception.show.*;
import com.bfhl.bookmyevent.exception.user.*;
import com.bfhl.bookmyevent.exception.venue.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.exc.InvalidFormatException;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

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

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ApiError> handleEventNotFound(EventNotFoundException ex) {
        HttpStatus httpStatus = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleInvalidEnum(HttpMessageNotReadableException ex) {

        Throwable cause = ex.getCause();
        if (cause instanceof InvalidFormatException ife &&
                ife.getTargetType().isEnum()) {

            Class<?> enumType = ife.getTargetType();
            String allowedValues = Arrays.stream(enumType.getEnumConstants())
                    .map(Object::toString)
                    .collect(Collectors.joining(", "));

            return ResponseEntity.badRequest().body(
                    new ApiError(
                            "Invalid value for field '%s'. Allowed values: %s"
                                    .formatted(ife.getPath().get(0), allowedValues)
                            , HttpStatus.BAD_REQUEST.value()
                    )
            );
        }

        return ResponseEntity.badRequest().body(
                new ApiError("Request body is invalid: " + cause, HttpStatus.BAD_REQUEST.value())
        );
    }

    @ExceptionHandler(ShowNotFoundException.class)
    public ResponseEntity<ApiError> handleShowNotFound(ShowNotFoundException ex) {
        HttpStatus httpStatus = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(ShowTimeConflictException.class)
    public ResponseEntity<ApiError> handleShowTimeConflict(ShowTimeConflictException ex) {
        HttpStatus httpStatus = HttpStatus.CONFLICT;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(ShowTimeInPastException.class)
    public ResponseEntity<ApiError> handleShowTimeInPast(ShowTimeInPastException ex) {
        HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(SeatNotFoundException.class)
    public ResponseEntity<ApiError> handleSeatNotFound(SeatNotFoundException ex) {
        HttpStatus httpStatus = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }

    @ExceptionHandler(SeatConflictException.class)
    public ResponseEntity<ApiError> handleSeatConflict(SeatConflictException ex) {
        HttpStatus httpStatus = HttpStatus.CONFLICT;
        return ResponseEntity.status(httpStatus)
                .body(new ApiError(ex.getMessage(), httpStatus.value()));
    }
}
