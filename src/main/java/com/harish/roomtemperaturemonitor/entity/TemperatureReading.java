package com.harish.roomtemperaturemonitor.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "temperature_readings")

public class TemperatureReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double temperature;
    private double humidity;
    private LocalDateTime recordedAt;

    public TemperatureReading(){

    }

    public TemperatureReading(double temperature, double humidity, LocalDateTime recordedAt){
        this.temperature = temperature;
        this.humidity = humidity;
        this.recordedAt = recordedAt;
    }
    public Long getId(){
        return id;
    }
    public double getTemperature(){
        return temperature;
    }
    public void setTemperature(double temperature){
        this.temperature = temperature;
    }
    public double getHumidity(){
        return humidity;
    }
    public void setHumidity(double humidity){
        this.humidity = humidity;
    }
    public LocalDateTime getRecordedAt(){
        return recordedAt;
    }
    public void setRecordedAt(LocalDateTime recordedAt){
        this.recordedAt = recordedAt;
    }
}
