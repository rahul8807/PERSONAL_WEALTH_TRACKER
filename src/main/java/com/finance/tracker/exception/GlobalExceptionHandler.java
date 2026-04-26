package com.finance.tracker.exception;

import com.finance.tracker.model.dto.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ApiResponse<Void>> handleResourceNotFound(
      ResourceNotFoundException ex, WebRequest request) {
    log.warn("Resource not found: {}", ex.getMessage());
    ApiResponse<Void> response = new ApiResponse<>(
        false,
        null,
        "Resource not found",
        List.of(ex.getMessage()),
        Instant.now()
    );
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }

  @ExceptionHandler(DuplicateResourceException.class)
  public ResponseEntity<ApiResponse<Void>> handleDuplicateResource(
      DuplicateResourceException ex, WebRequest request) {
    log.warn("Duplicate resource: {}", ex.getMessage());
    ApiResponse<Void> response = new ApiResponse<>(
        false,
        null,
        "Duplicate resource",
        List.of(ex.getMessage()),
        Instant.now()
    );
    return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<Void>> handleValidationException(
      MethodArgumentNotValidException ex, WebRequest request) {
    List<String> details = new ArrayList<>();
    ex.getBindingResult().getAllErrors().forEach(error -> {
      if (error instanceof FieldError) {
        String fieldName = ((FieldError) error).getField();
        String errorMessage = error.getDefaultMessage();
        details.add(fieldName + ": " + errorMessage);
      } else {
        details.add(error.getDefaultMessage());
      }
    });
    log.warn("Validation failed: {}", details);
    ApiResponse<Void> response = new ApiResponse<>(
        false,
        null,
        "Validation failed",
        details,
        Instant.now()
    );
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiResponse<Void>> handleGenericException(
      Exception ex, WebRequest request) {
    log.error("Unexpected error", ex);
    ApiResponse<Void> response = new ApiResponse<>(
        false,
        null,
        "Internal server error",
        List.of("An unexpected error occurred"),
        Instant.now()
    );
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
  }
}
