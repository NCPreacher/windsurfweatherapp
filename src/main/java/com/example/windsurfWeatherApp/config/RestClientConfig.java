package com.example.windsurfWeatherApp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient weatherRestClient(AppConfig config) {
        return RestClient.builder()
                .baseUrl(config.integration.url())
                .build();
    }
}
