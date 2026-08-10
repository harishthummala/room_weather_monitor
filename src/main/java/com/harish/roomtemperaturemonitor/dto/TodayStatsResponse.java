package com.harish.roomtemperaturemonitor.dto;

import java.time.LocalDate;

public record TodayStatsResponse(
        LocalDate date,
        double high,
        double low,
        double average
) {
}