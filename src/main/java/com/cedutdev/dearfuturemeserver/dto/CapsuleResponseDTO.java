package com.cedutdev.dearfuturemeserver.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record CapsuleResponseDTO(
        UUID id,
        String message,
        LocalDateTime createdAt,
        LocalDateTime unlockDate
) {
}
