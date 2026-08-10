package com.harish.roomtemperaturemonitor.dto;

import java.time.LocalDateTime;

public record CurrentReadingResponse(
        double temperature,
        double humidity,
        LocalDateTime recordedAt
) {
}