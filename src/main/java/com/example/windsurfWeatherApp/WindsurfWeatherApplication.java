package com.example.windsurfWeatherApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class WindsurfWeatherApplication {

    static void main(String[] args) {
        SpringApplication.run(WindsurfWeatherApplication.class, args);
    }

}
