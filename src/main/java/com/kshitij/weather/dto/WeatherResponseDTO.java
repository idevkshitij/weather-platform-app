package com.kshitij.weather.dto;

public class WeatherResponseDTO {

    private String city;
    private double temperature;
    private double feelsLike;
    private int humidity;
    private String weather;
    private double windSpeed;

    public WeatherResponseDTO() {}

    public WeatherResponseDTO(String city, double temperature, double feelsLike,
                              int humidity, String weather, double windSpeed) {
        this.city = city;
        this.temperature = temperature;
        this.feelsLike = feelsLike;
        this.humidity = humidity;
        this.weather = weather;
        this.windSpeed = windSpeed;
    }

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public double getTemperature() {
		return temperature;
	}

	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}

	public double getFeelsLike() {
		return feelsLike;
	}

	public void setFeelsLike(double feelsLike) {
		this.feelsLike = feelsLike;
	}

	public int getHumidity() {
		return humidity;
	}

	public void setHumidity(int humidity) {
		this.humidity = humidity;
	}

	public String getWeather() {
		return weather;
	}

	public void setWeather(String weather) {
		this.weather = weather;
	}

	public double getWindSpeed() {
		return windSpeed;
	}

	public void setWindSpeed(double windSpeed) {
		this.windSpeed = windSpeed;
	}
    
    

}