package org.example.inventoryservice.exception;

import java.time.LocalDateTime;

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