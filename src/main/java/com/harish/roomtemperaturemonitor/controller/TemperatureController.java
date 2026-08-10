package com.harish.roomtemperaturemonitor.controller;
import java.time.ZoneId;
import com.harish.roomtemperaturemonitor.entity.TemperatureReading;
import com.harish.roomtemperaturemonitor.repository.TemperatureReadingRepository;
import org.springframework.web.bind.annotation.*;
import com.harish.roomtemperaturemonitor.dto.CurrentReadingResponse;
import com.harish.roomtemperaturemonitor.dto.TodayStatsResponse;

import com.harish.roomtemperaturemonitor.dto.DailyStatsResponse;
import com.harish.roomtemperaturemonitor.dto.MonthlyStatsResponse;
import com.harish.roomtemperaturemonitor.dto.YearlyStatsResponse;

import com.harish.roomtemperaturemonitor.dto.HourlyStatsResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/readings")



public class TemperatureController {

    private final TemperatureReadingRepository repository;

    public TemperatureController(TemperatureReadingRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public String receiveReading(@RequestBody TemperatureRequest request) {

        TemperatureReading reading = new TemperatureReading(
                request.temperature(),
                request.humidity(),
                LocalDateTime.now(ZoneId.of("Asia/Kolkata"))
        );

        repository.save(reading);

        System.out.println("Temperature: " + request.temperature());
        System.out.println("Humidity: " + request.humidity());

        return "Reading saved";
    }
    @GetMapping("/current")
    public CurrentReadingResponse getCurrentReading() {

        TemperatureReading reading =
                repository.findTopByOrderByRecordedAtDesc()
                        .orElseThrow(() ->
                                new RuntimeException("No readings available"));

        return new CurrentReadingResponse(
                reading.getTemperature(),
                reading.getHumidity(),
                reading.getRecordedAt()
        );
    }
    @GetMapping("/today")
    public TodayStatsResponse getTodayStats() {

        LocalDateTime start =
                LocalDateTime.now()
                        .toLocalDate()
                        .atStartOfDay();

        LocalDateTime end =
                start.plusDays(1);

        Double high =
                repository.findMaxTemperature(start, end);

        Double low =
                repository.findMinTemperature(start, end);

        Double average =
                repository.findAverageTemperature(start, end);

        return new TodayStatsResponse(
                start.toLocalDate(),
                high != null ? high : 0,
                low != null ? low : 0,
                average != null ? average : 0
        );
    }
    @GetMapping("/hourly")
    public List<HourlyStatsResponse> getHourlyStats() {

        LocalDateTime start =
                LocalDateTime.now()
                        .toLocalDate()
                        .atStartOfDay();

        LocalDateTime end =
                start.plusDays(1);

        List<Object[]> results =
                repository.findHourlyStatistics(start, end);

        List<HourlyStatsResponse> response = new ArrayList<>();

        for (Object[] row : results) {

            LocalDateTime hour = (LocalDateTime) row[0];

            double high = ((Number) row[1]).doubleValue();

            double low = ((Number) row[2]).doubleValue();

            double average = ((Number) row[3]).doubleValue();

            response.add(
                    new HourlyStatsResponse(
                            hour,
                            high,
                            low,
                            average
                    )
            );
        }

        return response;
    }
    @GetMapping("/daily")
    public List<DailyStatsResponse> getDailyStats() {

        LocalDateTime end =
                LocalDateTime.now()
                        .toLocalDate()
                        .plusDays(1)
                        .atStartOfDay();

        LocalDateTime start =
                end.minusDays(30);

        List<Object[]> results =
                repository.findDailyStatistics(start, end);

        List<DailyStatsResponse> response = new ArrayList<>();

        for (Object[] row : results) {

            LocalDate date = (LocalDate) row[0];
            double high = ((Number) row[1]).doubleValue();

            double low = ((Number) row[2]).doubleValue();

            double average = ((Number) row[3]).doubleValue();

            response.add(
                    new DailyStatsResponse(
                            date,
                            high,
                            low,
                            average
                    )
            );
        }

        return response;
    }

    @GetMapping("/monthly")
    public List<MonthlyStatsResponse> getMonthlyStats() {

        LocalDateTime end =
                LocalDateTime.now()
                        .withDayOfMonth(1)
                        .toLocalDate()
                        .plusMonths(1)
                        .atStartOfDay();

        LocalDateTime start =
                end.minusMonths(12);

        List<Object[]> results =
                repository.findMonthlyStatistics(start, end);

        List<MonthlyStatsResponse> response = new ArrayList<>();

        for (Object[] row : results) {

            String month = (String) row[0];

            double high = ((Number) row[1]).doubleValue();

            double low = ((Number) row[2]).doubleValue();

            double average = ((Number) row[3]).doubleValue();

            response.add(
                    new MonthlyStatsResponse(
                            month,
                            high,
                            low,
                            average
                    )
            );
        }

        return response;
    }
    @GetMapping("/yearly")
    public List<YearlyStatsResponse> getYearlyStats() {

        LocalDateTime end =
                LocalDateTime.of(
                        LocalDateTime.now().getYear() + 1,
                        1,
                        1,
                        0,
                        0
                );

        LocalDateTime start =
                end.minusYears(5);

        List<Object[]> results =
                repository.findYearlyStatistics(start, end);

        List<YearlyStatsResponse> response = new ArrayList<>();

        for (Object[] row : results) {

            int year = ((Number) row[0]).intValue();

            double high = ((Number) row[1]).doubleValue();

            double low = ((Number) row[2]).doubleValue();

            double average = ((Number) row[3]).doubleValue();

            response.add(
                    new YearlyStatsResponse(
                            year,
                            high,
                            low,
                            average
                    )
            );
        }

        return response;
    }


    public record TemperatureRequest(
            double temperature,
            double humidity
    ) {
    }
}