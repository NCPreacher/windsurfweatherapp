package com.example.windsurfWeatherApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record WeatherData(

        @JsonProperty("app_max_temp")
        double appMaxTemp,

        @JsonProperty("app_min_temp")
        double appMinTemp,

        int clouds,

        @JsonProperty("clouds_hi")
        int cloudsHi,

        @JsonProperty("clouds_low")
        int cloudsLow,

        @JsonProperty("clouds_mid")
        int cloudsMid,

        LocalDate datetime,

        double dewpt,

        @JsonProperty("high_temp")
        double highTemp,

        @JsonProperty("low_temp")
        double lowTemp,

        @JsonProperty("max_dhi")
        Double maxDhi, // nullable

        @JsonProperty("max_temp")
        double maxTemp,

        @JsonProperty("min_temp")
        double minTemp,

        @JsonProperty("moon_phase")
        double moonPhase,

        @JsonProperty("moon_phase_lunation")
        double moonPhaseLunation,

        @JsonProperty("moonrise_ts")
        long moonriseTs,

        @JsonProperty("moonset_ts")
        long moonsetTs,

        int ozone,
        int pop,
        double precip,
        int pres,
        int rh,
        int slp,
        double snow,

        @JsonProperty("snow_depth")
        double snowDepth,

        @JsonProperty("sunrise_ts")
        long sunriseTs,

        @JsonProperty("sunset_ts")
        long sunsetTs,

        double temp,
        long ts,
        int uv,

        @JsonProperty("valid_date")
        LocalDate validDate,

        double vis,

        Weather weather,

        @JsonProperty("wind_cdir")
        String windCdir,

        @JsonProperty("wind_cdir_full")
        String windCdirFull,

        @JsonProperty("wind_dir")
        int windDir,

        @JsonProperty("wind_gust_spd")
        double windGustSpd,

        @JsonProperty("wind_spd")
        double windSpd
) {}
