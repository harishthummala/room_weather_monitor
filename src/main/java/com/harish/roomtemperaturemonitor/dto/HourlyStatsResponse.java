package com.harish.roomtemperaturemonitor.dto;

import java.time.LocalDateTime;

public record HourlyStatsResponse(
        LocalDateTime hour,
        double high,
        double low,
        double average
) {
}