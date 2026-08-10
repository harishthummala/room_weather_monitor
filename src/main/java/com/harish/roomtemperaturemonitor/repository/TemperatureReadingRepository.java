package com.harish.roomtemperaturemonitor.repository;

import com.harish.roomtemperaturemonitor.entity.TemperatureReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.time.LocalDateTime;
import java.util.Optional;

public interface TemperatureReadingRepository
        extends JpaRepository<TemperatureReading, Long> {

    Optional<TemperatureReading> findTopByOrderByRecordedAtDesc();

    @Query("""
        SELECT MAX(t.temperature)
        FROM TemperatureReading t
        WHERE t.recordedAt >= :start
        AND t.recordedAt < :end
    """)
    Double findMaxTemperature(
            LocalDateTime start,
            LocalDateTime end
    );

    @Query("""
        SELECT MIN(t.temperature)
        FROM TemperatureReading t
        WHERE t.recordedAt >= :start
        AND t.recordedAt < :end
    """)
    Double findMinTemperature(
            LocalDateTime start,
            LocalDateTime end
    );

    @Query("""
        SELECT AVG(t.temperature)
        FROM TemperatureReading t
        WHERE t.recordedAt >= :start
        AND t.recordedAt < :end
    """)
    Double findAverageTemperature(
            LocalDateTime start,
            LocalDateTime end
    );

    @Query(value = """
        SELECT date_trunc('hour', recorded_at) AS hour,
            MAX(temperature) AS high,
            MIN(temperature) AS low,
            AVG(temperature) AS average
        FROM temperature_readings
        WHERE recorded_at >= :start
        AND recorded_at < :end
        GROUP BY date_trunc('hour', recorded_at)
        ORDER BY hour
        """, nativeQuery = true)
    List<Object[]> findHourlyStatistics(
            LocalDateTime start,
            LocalDateTime end
    );
    @Query(value = """
        SELECT
            DATE(recorded_at) AS reading_date,
            MAX(temperature) AS high,
            MIN(temperature) AS low,
            AVG(temperature) AS average
        FROM temperature_readings
        WHERE recorded_at >= :start
        AND recorded_at < :end
        GROUP BY DATE(recorded_at)
        ORDER BY reading_date DESC
        """, nativeQuery = true)
    List<Object[]> findDailyStatistics(
            LocalDateTime start,
            LocalDateTime end
    );
    @Query(value = """
        SELECT
            TO_CHAR(recorded_at, 'YYYY-MM') AS month,
            MAX(temperature) AS high,
            MIN(temperature) AS low,
            AVG(temperature) AS average
        FROM temperature_readings
        WHERE recorded_at >= :start
        AND recorded_at < :end
        GROUP BY TO_CHAR(recorded_at, 'YYYY-MM')
        ORDER BY month DESC
        """, nativeQuery = true)
    List<Object[]> findMonthlyStatistics(
            LocalDateTime start,
            LocalDateTime end
    );
    @Query(value = """
        SELECT
            EXTRACT(YEAR FROM recorded_at) AS year,
            MAX(temperature) AS high,
            MIN(temperature) AS low,
            AVG(temperature) AS average
        FROM temperature_readings
        WHERE recorded_at >= :start
        AND recorded_at < :end
        GROUP BY EXTRACT(YEAR FROM recorded_at)
        ORDER BY year DESC
        """, nativeQuery = true)
    List<Object[]> findYearlyStatistics(
            LocalDateTime start,
            LocalDateTime end
    );

}