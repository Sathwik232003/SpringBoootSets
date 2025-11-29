package com.hackerrank.weather.controller;

import com.hackerrank.weather.model.Weather;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.weather.repository.WeatherRepository;

import java.util.List;
import java.util.Optional;

@RestController
public class WeatherApiRestController {
	
	@Autowired
	WeatherRepository repo;

    @GetMapping("/weather")
    public ResponseEntity<List<Weather>> shouldGetAll(){
        List<Weather> details = repo.findAll(Sort.by("id").ascending());
        return new ResponseEntity<>(details, HttpStatus.OK);
//    	return ResponseEntity.status(200).body(repo.findAll(Sort.by("id").ascending()));
    }

    @PostMapping("/weather")
    public ResponseEntity<?> shouldCreateRecord(@RequestBody Weather weather){
       Weather w= repo.save(weather);
       
        return ResponseEntity.status(HttpStatus.CREATED).body(w);
    }

    @GetMapping("weather/{id}")
    public ResponseEntity<?> shouldGetById(@PathVariable int id){
    	Weather weather = repo.findById(id).orElse(null);
		if (weather==null) {
		    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			//return ResponseEntity.status(404).build();
		}
    	return new ResponseEntity<>(weather,HttpStatus.OK);
    }
    
    @DeleteMapping("weather/{id}")
    public ResponseEntity<?> shouldDeleteById(@PathVariable int id){
    	Weather weather = repo.findById(id).orElse(null);
		if (weather != null) {
			repo.deleteById(id);
		    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



	
}
