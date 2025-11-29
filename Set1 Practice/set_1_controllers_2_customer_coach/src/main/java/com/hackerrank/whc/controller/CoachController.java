package com.hackerrank.whc.controller;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.whc.model.Coach;
import com.hackerrank.whc.repository.CoachRepository;

@RestController
public class CoachController {

    final CoachRepository coachRepository;

    public CoachController(CoachRepository coachRepository) {
        this.coachRepository = coachRepository;
    }
    
    @PostMapping("/api/coach")
    public ResponseEntity<?> addCoach(@RequestBody Coach coach){
    	return ResponseEntity.status(HttpStatus.CREATED).body(coachRepository.save(coach));
    }
    
    @GetMapping("/api/coach")
    public ResponseEntity<?> getCoach(){
    	List<Coach> coach = coachRepository.findAll(Sort.by("id").ascending());
    	return ResponseEntity.status(HttpStatus.OK).body(coach);
    }
    
    @GetMapping("/api/coach/{id}")
    public ResponseEntity<?> getCoachById(@PathVariable int id){
    	Coach coach = coachRepository.findById(id).orElse(null);
    	if(coach==null) {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	}
    	return ResponseEntity.status(200).body(coach);
    }
}
