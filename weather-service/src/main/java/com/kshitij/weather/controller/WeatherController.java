package com.kshitij.weather.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kshitij.weather.client.WeatherClient;
import com.kshitij.weather.dto.WeatherResponseDTO;
import com.kshitij.weather.service.WeatherService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/weather")
public class WeatherController {

	private final WeatherService weatherService;
	
	public WeatherController(WeatherService weatherService, WeatherClient weatherClient) {
		this.weatherService = weatherService;
	}
	
	@GetMapping
	public Mono<WeatherResponseDTO> getWeather(@RequestParam String city){
		return weatherService.getWeather(city);
	}
	
}
