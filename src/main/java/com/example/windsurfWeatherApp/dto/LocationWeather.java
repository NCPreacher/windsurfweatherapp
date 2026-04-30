package com.example.windsurfWeatherApp.dto;

public record LocationWeather(
        String city,
        WeatherData data
) {}