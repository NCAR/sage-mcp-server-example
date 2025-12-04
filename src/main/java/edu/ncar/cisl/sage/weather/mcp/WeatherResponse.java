package edu.ncar.cisl.sage.weather.mcp;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public record WeatherResponse(Current current, @JsonProperty("current_units") CurrentUnits currentUnits) {
    public record Current(LocalDateTime time, int interval, double temperature_2m) {}
    public record CurrentUnits(String time, String interval, String temperature_2m) {}
}