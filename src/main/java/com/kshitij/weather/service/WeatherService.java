package com.kshitij.weather.service;

import org.springframework.stereotype.Service;

import com.kshitij.weather.client.WeatherClient;
import com.kshitij.weather.dto.WeatherResponseDTO;

import reactor.core.publisher.Mono;

@Service
public class WeatherService {
	
	private final WeatherClient weatherClient;
	
	public WeatherService(WeatherClient weatherClient) {
		this.weatherClient = weatherClient;
	}
	
	public Mono<WeatherResponseDTO> getWeather(String city){
		return weatherClient.getWeather(city);
	}


}
