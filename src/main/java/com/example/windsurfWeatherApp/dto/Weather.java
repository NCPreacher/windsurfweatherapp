package com.example.windsurfWeatherApp.dto;

public record Weather(
        String icon,
        int code,
        String description
) {}