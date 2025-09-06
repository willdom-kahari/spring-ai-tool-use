package com.waduclay.springaitoolcalling;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

/**
 * @author <a href="mailto:developer.wadu@gmail.com">Willdom Kahari</a>
 */
@Service
public class WeatherService {
    private static final Logger log = LoggerFactory.getLogger(WeatherService.class);
    private final RestClient restClient;
    @Value("${weather.api.key}")
    private String weatherApiKey;

    public WeatherService(@Value("${weather.api.url}") String weatherApiUrl) {
        this.restClient = RestClient.create(weatherApiUrl);
    }


    @Tool(name = "getWeather", description = "Get the current weather conditions for the given city")
    public Response getWeather(Request request) {
        log.info("Weather request: {}", request);
        Response response = restClient.get()
                .uri("/v1/current.json?key={key}&q={q}&aqi=no", weatherApiKey, request.city)
                .retrieve()
                .body(Response.class);

        log.info("Weather body: {}", response);
        return response;
    }

    public record Request(String city) {
    }

    public record Response(Location location, Current current) {
    }

    public record Location(String name, String region, String country, long lat, long lon) {
    }

    public record Current(String temp_c, Condition condition, String wind_kph, String humidity) {
    }

    public record Condition(String text) {
    }
}
