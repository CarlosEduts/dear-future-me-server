package com.cedutdev.dearfuturemeserver.dto;

import java.time.LocalDateTime;

public record CapsuleRequestDTO(
        String message,
        LocalDateTime unlockDate
) {
}
