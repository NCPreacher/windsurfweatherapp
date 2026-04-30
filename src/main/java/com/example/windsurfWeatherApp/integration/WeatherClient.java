package com.example.windsurfWeatherApp.integration;

import com.example.windsurfWeatherApp.config.AppConfig;
import com.example.windsurfWeatherApp.config.properties.Location;
import com.example.windsurfWeatherApp.dto.WeatherResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@AllArgsConstructor
public class WeatherClient {

    private final AppConfig config;
    private final RestClient weatherRestClient;

    public WeatherResponse getForecastByCoordinates(Location location) {
        return weatherRestClient.get()
                .uri("/forecast/daily", uriBuilder -> uriBuilder
                        .queryParam("lat", location.latitude())
                        .queryParam("lon", location.longitude())
                        .queryParam("key", config.getIntegration().key())
                        .build()
                )
                .retrieve()
                .body(WeatherResponse.class);
    }

    public WeatherResponse getForecastByCityName(Location location) {
        return weatherRestClient.get()
                .uri("/forecast/daily", uriBuilder -> uriBuilder
                        .queryParam("city", location.city())
                        .queryParam("key", config.getIntegration().key())
                        .build()
                )
                .retrieve()
                .body(WeatherResponse.class);
    }
}
