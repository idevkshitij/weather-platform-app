package com.kshitij.weather.client;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.kshitij.weather.dto.WeatherResponseDTO;

import reactor.core.publisher.Mono;

@Component
public class WeatherClient {

	private final WebClient webClient;
	
	private final String apiKey;
	
	public WeatherClient(WebClient webClient, @Value("${weather.api.key}") String apiKey) {
		this.webClient = webClient;
		this.apiKey = apiKey;
	}
	
	public Mono<WeatherResponseDTO> getWeather(String city){
		
		return webClient.get()
				.uri(uriBuilder -> uriBuilder
						.scheme("https")
						.host("api.openweathermap.org")
						.path("/data/2.5/weather")
						.queryParam("q", city)
						.queryParam("appid", apiKey)
						.queryParam("units", "metric")
						.build()
					)
				.retrieve()
				.bodyToMono(Map.class)
				.map(this::mapToDTO);
	}
	
    @SuppressWarnings("unchecked")
	private WeatherResponseDTO mapToDTO(Map<String, Object> data) {

        Map<String, Object> main = (Map<String, Object>) data.get("main");
        Map<String, Object> wind = (Map<String, Object>) data.get("wind");
        Map<String, Object> weatherObj = ((java.util.List<Map<String, Object>>) data.get("weather")).get(0);

        return new WeatherResponseDTO(
                (String) data.get("name"),
                ((Number) main.get("temp")).doubleValue(),
                ((Number) main.get("feels_like")).doubleValue(),
                ((Number) main.get("humidity")).intValue(),
                (String) weatherObj.get("main"),
                ((Number) wind.get("speed")).doubleValue()
        );
    }
	
}
