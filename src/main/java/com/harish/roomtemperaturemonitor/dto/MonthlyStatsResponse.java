package com.harish.roomtemperaturemonitor.dto;

public record MonthlyStatsResponse(
        String month,
        double high,
        double low,
        double average
) {
}