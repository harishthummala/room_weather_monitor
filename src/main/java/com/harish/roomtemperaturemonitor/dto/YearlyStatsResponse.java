package com.harish.roomtemperaturemonitor.dto;

public record YearlyStatsResponse(
        int year,
        double high,
        double low,
        double average
) {
}