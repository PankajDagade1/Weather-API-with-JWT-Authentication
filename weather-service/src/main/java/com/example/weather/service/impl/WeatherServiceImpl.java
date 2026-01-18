package com.example.weather.service.impl;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.weather.entity.Weather;
import com.example.weather.exception.CityNotFoundException;
import com.example.weather.exception.WeatherIdNotFoundException;
import com.example.weather.repository.WeatherRepository;
import com.example.weather.service.WeatherService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class WeatherServiceImpl implements WeatherService {
	
	
	@Autowired private WeatherRepository weatherRepository;

	@Override
	@Cacheable(value = "weather", key = "#city")
	public String getWeatherByCity(String city) {
		
		log.info("Fetching data from DB for city : {}"+city);
		Optional<Weather> optWeather =  weatherRepository.findByCity(city);
		return optWeather.map(Weather::getForecast).orElse("Weather data not found");
	}

	@Override
	@CachePut(value = "weather")
	public Weather addWeather(Weather weather) {
		Weather savedWeather = weatherRepository.save(weather);
		log.info("saved weather : {}",weather);
		return savedWeather;
	}

	@Override
	@Cacheable(value = "weather")
	public List<Weather> getAllWeather() {
		List<Weather> weathers = weatherRepository.findAll();
		log.info("list of weather : {}:");
		return weathers;
	}

	@Override
	@Cacheable(value = "weather", key = "#id")
	public Weather getWeatherById(Long id) {
		
		Weather weather = weatherRepository.findById(id)
				.orElseThrow(() -> new WeatherIdNotFoundException("Id not found Exception"));
		
		log.info("weather by id : {}", id);
		return weather;
	}

	@Override
	@CachePut(value = "weather")
	public Weather updateWeather(String city, Weather weather) {
		
		log.info("find weather by city : {}",city);
		Weather existingWeather = weatherRepository.findByCity(city)
				.orElseThrow(() -> new CityNotFoundException("city not found"));
		
		log.info("update exisitng weather {} "+weather);
		existingWeather.setCity(weather.getCity());
		existingWeather.setForecast(weather.getForecast());
		
		Weather updatedWeather = weatherRepository.save(existingWeather);
		log.info("updated weather : "+updatedWeather);
		return updatedWeather;
	}

	@Override
	@CacheEvict(value = "weather", key = "#city")
	public Weather deleteWeatherByCity(String city) {
		
	    log.info("find weather by city or if not found throw exception : "+city);
	    Weather weather = weatherRepository.findByCity(city)
	            .orElseThrow(() -> new CityNotFoundException("City not found"));

	    log.info("delete weather by city ");
	    weatherRepository.delete(weather);

	    return weather;
	}


}
