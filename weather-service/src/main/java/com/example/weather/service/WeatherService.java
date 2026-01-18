package com.example.weather.service;

import java.util.List;

import com.example.weather.entity.Weather;

public interface WeatherService {

	String getWeatherByCity(String city);

	Weather addWeather(Weather weather);

	List<Weather> getAllWeather();

	Weather getWeatherById(Long id);

	Weather updateWeather(String city, Weather weather);
	
	Weather deleteWeatherByCity(String city);
}
