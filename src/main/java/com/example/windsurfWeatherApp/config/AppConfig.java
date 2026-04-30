package com.example.windsurfWeatherApp.config;

import com.example.windsurfWeatherApp.config.properties.Integration;
import com.example.windsurfWeatherApp.config.properties.Location;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Getter
@Setter
@Validated
@ConfigurationProperties(prefix = "app")
public class AppConfig {

    @NotNull
    @Valid
    Integration integration;

    @NotEmpty
    List<Location> locations;
}
