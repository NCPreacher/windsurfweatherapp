package com.example.windsurfWeatherApp.config.properties;

import jakarta.validation.constraints.NotBlank;

public record Integration(

        @NotBlank
        String url,

        @NotBlank
        String key
) { }
