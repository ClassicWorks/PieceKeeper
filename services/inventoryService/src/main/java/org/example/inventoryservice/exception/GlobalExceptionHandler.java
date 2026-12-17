package org.example.inventoryservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Handle 400 validation errors */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidationException(MethodArgumentNotValidException e) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Invalid request data"
        );
        return ResponseEntity.status(status).body(errorResponse);
    }

    /** Handle 401 unauthorized */
    @ExceptionHandler(HttpClientErrorException.Unauthorized.class)
    public ResponseEntity<ErrorResponseDTO> handleUnauthorized() {
        HttpStatus status = HttpStatus.UNAUTHORIZED;
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Invalid API credentials"
        );
        return ResponseEntity.status(status).body(errorResponse);
    }

    /** Handle 429 too many requests from external client */
    @ExceptionHandler(HttpClientErrorException.TooManyRequests.class)
    public ResponseEntity<ErrorResponseDTO> handleTooManyRequests() {
        HttpStatus status = HttpStatus.TOO_MANY_REQUESTS;
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Please try again later"
        );
        return ResponseEntity.status(status).body(errorResponse);
    }

    /** Handle 503 service unavailable */
    @ExceptionHandler(HttpServerErrorException.ServiceUnavailable.class)
    public ResponseEntity<ErrorResponseDTO> handleServiceUnavailable() {
        HttpStatus status = HttpStatus.SERVICE_UNAVAILABLE;
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Service is currently unavailable"
        );
        return ResponseEntity.status(status).body(errorResponse);
    }

    /** 500 Fallback exception handler */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleException(Exception e) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Something went wrong"
        );
        return ResponseEntity.status(status).body(errorResponse);
    }
}