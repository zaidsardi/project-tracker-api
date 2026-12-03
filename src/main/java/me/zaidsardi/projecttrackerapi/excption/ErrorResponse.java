package me.zaidsardi.projecttrackerapi.excption;

import java.time.LocalDateTime;

public record ErrorResponse(int statusCode,
                            String error,
                            String message,
                            LocalDateTime timestamp) {
}
