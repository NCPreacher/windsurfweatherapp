package com.example.windsurfWeatherApp.service;

import ch.qos.logback.core.util.StringUtil;
import com.example.windsurfWeatherApp.config.AppConfig;
import com.example.windsurfWeatherApp.config.properties.Location;
import com.example.windsurfWeatherApp.dto.LocationWeather;
import com.example.windsurfWeatherApp.dto.WeatherResponse;
import com.example.windsurfWeatherApp.integration.WeatherClient;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.Optional;

@Service
@AllArgsConstructor
public class WeatherService {

    private final AppConfig config;
    private final WeatherClient client;

    public LocationWeather getBestLocationForDate(LocalDate date) {
        return config.getLocations().stream()
                .map(this::GetLocationForecast)
                .map(weatherResponse -> getLocationWeatherForDate(date, weatherResponse))
                .flatMap(Optional::stream)
                .filter(this::isLocationSuitable)
                .max(Comparator.comparing(this::calculateScore))
                .orElse(null);
    }

    private WeatherResponse GetLocationForecast(Location location) {
        return StringUtil.isNullOrEmpty(location.city())
                ? client.getForecastByCoordinates(location)
                : client.getForecastByCityName(location);
    }

    private Optional<LocationWeather> getLocationWeatherForDate(LocalDate date, WeatherResponse weatherResponse) {
        return weatherResponse.data().stream()
                .filter(weatherData -> weatherData.datetime().equals(date))
                .map(weatherData -> new LocationWeather(weatherResponse.cityName(), weatherData))
                .findFirst();
    }

    private boolean isLocationSuitable(LocationWeather locationWeather) {
        double temperature = locationWeather.data().temp();
        double windSpeed = locationWeather.data().windSpd();
        return (temperature >= 5 && temperature <= 35) && (windSpeed >= 5 && windSpeed <= 18);
    }

    private double calculateScore(LocationWeather locationWeather) {
        double temperature = locationWeather.data().temp();
        double windSpeed = locationWeather.data().windSpd();
        return windSpeed * 3 + temperature;
    }
}
