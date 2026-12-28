package com.pbl.fridgeguard.api;

import com.pbl.fridgeguard.service.AlertNotFoundException;
import com.pbl.fridgeguard.service.ApplianceNotFoundException;
import com.pbl.fridgeguard.service.DuplicateApplianceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    record ErrorResponse(String error, String message) {
    }

    @ExceptionHandler({ApplianceNotFoundException.class, AlertNotFoundException.class})
    ResponseEntity<ErrorResponse> notFound(RuntimeException e) {
        return error(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(DuplicateApplianceException.class)
    ResponseEntity<ErrorResponse> conflict(DuplicateApplianceException e) {
        return error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    ResponseEntity<ErrorResponse> badRequest(RuntimeException e) {
        return error(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ErrorResponse> invalidBody(MethodArgumentNotValidException e) {
        return error(HttpStatus.BAD_REQUEST, "Invalid request body");
    }

    private static ResponseEntity<ErrorResponse> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(new ErrorResponse(status.name(), message));
    }
}