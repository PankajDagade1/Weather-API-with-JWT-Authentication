package com.example.weather.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.weather.entity.Weather;

import com.example.weather.service.WeatherService;

@RestController
@RequestMapping("/weather")
public class WeatherController {

	@Autowired private WeatherService weatherService;
	
	@GetMapping("/city/{city}")
	public ResponseEntity<String> getWeatherByCity(@RequestParam("city") String city)
	{
		String weatherByCity = weatherService.getWeatherByCity(city);
		return new ResponseEntity<>(weatherByCity, HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<Weather> addWeather(@RequestBody Weather weather)
	{
		Weather savedWeather = weatherService.addWeather(weather);
		return new ResponseEntity<>(savedWeather, HttpStatus.CREATED);
	}
	
	@GetMapping("/weathers")
	public ResponseEntity<List<Weather>> getAllWeather() {
		List<Weather> weathers = weatherService.getAllWeather();
		return new ResponseEntity<List<Weather>>(weathers, HttpStatus.OK);
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<Weather> getWeatherById(@PathVariable("id") Long id) {
		Weather weather = weatherService.getWeatherById(id);
		return new ResponseEntity<Weather>(weather, HttpStatus.OK);
	}
	
	@PutMapping
	public ResponseEntity<Weather> updateWeather(@RequestParam("city") String city, @RequestBody Weather weather)
	{
		Weather updatedWeather = weatherService.updateWeather(city, weather);
		return new ResponseEntity<>(updatedWeather, HttpStatus.OK);
	}
	
	@DeleteMapping("/{city}")
	public ResponseEntity<Weather> deleteWeatherByCity(@PathVariable("city") String city)
	{
		Weather deletedWeather =weatherService.deleteWeatherByCity(city);
		return new ResponseEntity<Weather>(deletedWeather, HttpStatus.OK);
	}
}
