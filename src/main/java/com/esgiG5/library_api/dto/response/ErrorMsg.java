package com.esgiG5.library_api.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorMsg(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> details
) {
}