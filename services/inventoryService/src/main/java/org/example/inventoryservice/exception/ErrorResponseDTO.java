package org.example.inventoryservice.exception;

import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.Map;

/**
 *
 * @param timestamp = when error occured
 * @param status = HTTP-status
 * @param error = HTTP-status name
 * @param message = Description
 */

public record ErrorResponseDTO(
        LocalDateTime timestamp,
        int status,
        String error,
        String message
) {}