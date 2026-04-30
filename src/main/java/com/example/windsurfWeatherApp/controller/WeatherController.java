package com.example.windsurfWeatherApp.controller;

import com.example.windsurfWeatherApp.dto.LocationWeather;
import com.example.windsurfWeatherApp.service.WeatherService;
import jakarta.validation.constraints.FutureOrPresent;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@Validated
@RestController
@RequestMapping("api/v1")
@AllArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping("/weather")
    public LocationWeather weather(@RequestParam @FutureOrPresent LocalDate date) {
        if (date.isAfter(LocalDate.now().plusDays(7)))
            throw new IllegalArgumentException("Date too far in future (max 7 days)");

        return weatherService.getBestLocationForDate(date);
    }
}
