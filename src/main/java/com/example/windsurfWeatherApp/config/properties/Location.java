package com.example.windsurfWeatherApp.config.properties;

import org.springframework.util.StringUtils;

import java.util.Objects;

public record Location(
        String city,
        Double latitude,
        Double longitude
) {
    public Location {
        if (!StringUtils.hasText(city) && (Objects.isNull(latitude) || Objects.isNull(longitude))) {
            throw new IllegalArgumentException(
                    "Provide either city or latitude + longitude"
            );
        }
    }
}
