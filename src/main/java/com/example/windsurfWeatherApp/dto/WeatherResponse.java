package com.example.windsurfWeatherApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record WeatherResponse(

        @JsonProperty("city_name")
        String cityName,

        @JsonProperty("country_code")
        String countryCode,

        List<WeatherData> data,

        double lat,
        double lon,

        @JsonProperty("state_code")
        String stateCode,

        String timezone
) {}