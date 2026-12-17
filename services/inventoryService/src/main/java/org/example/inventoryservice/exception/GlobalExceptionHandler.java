package org.example.inventoryservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Handle 400 validation errors */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidationException(MethodArgumentNotValidException e) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        log.warn("400: bad request - {}" , e.getMessage());
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Ogiltig förfrågningsdata"
        );
        return ResponseEntity.status(status).body(errorResponse);
    }

    /** Handle 401 unauthorized */
    @ExceptionHandler(HttpClientErrorException.Unauthorized.class)
    public ResponseEntity<ErrorResponseDTO> handleUnauthorized(HttpClientErrorException.Unauthorized e) {
        HttpStatus status = HttpStatus.UNAUTHORIZED;
        log.warn("401: unauthorzed - {} ", e.getMessage());
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Ogiltiga API-uppgifter"
        );
        return ResponseEntity.status(status).body(errorResponse);
    }

    /** Handle 429 too many requests from external client */
    @ExceptionHandler(HttpClientErrorException.TooManyRequests.class)
    public ResponseEntity<ErrorResponseDTO> handleTooManyRequests(HttpClientErrorException.TooManyRequests e) {
        HttpStatus status = HttpStatus.TOO_MANY_REQUESTS;
        log.warn("429: too many requests - {} ", e.getMessage());
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Prova igen senare"
        );
        return ResponseEntity.status(status).body(errorResponse);
    }

    /** Handle 503 service unavailable */
    @ExceptionHandler(HttpServerErrorException.ServiceUnavailable.class)
    public ResponseEntity<ErrorResponseDTO> handleServiceUnavailable(HttpServerErrorException.ServiceUnavailable e) {
        HttpStatus status = HttpStatus.SERVICE_UNAVAILABLE;
        log.warn("503: service unavailable - {}", e.getMessage());

        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Service är inte tillgänglig"
        );

        return ResponseEntity.status(status).body(errorResponse);
    }

    /** Handle 404 when no matching endpoint is found */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNoResourceFound(NoResourceFoundException e) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        log.warn("404: resource not found - {} ", e.getMessage());
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                "Resursen hittades inte"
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
                "Något gick snett"
        );
        log.error("500: unexpected error - {}", e.getMessage(), e);

        return ResponseEntity.status(status).body(errorResponse);
    }
}