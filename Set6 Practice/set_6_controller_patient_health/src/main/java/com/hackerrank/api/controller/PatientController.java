package com.hackerrank.api.controller;

import com.hackerrank.api.exception.BadRequestException;
import com.hackerrank.api.exception.ElementNotFoundException;
import com.hackerrank.api.model.Patient;
import com.hackerrank.api.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {
  private final PatientService patientService;

  @Autowired
  public PatientController(PatientService patientService) {
    this.patientService = patientService;
  }

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public List<Patient> getAllPatient() {
    return patientService.getAllPatient();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
	  if(patient.getId()!=null) {
		  throw new BadRequestException("Bad Request");
	  }
    return ResponseEntity.status(HttpStatus.CREATED).body(patientService.createNewPatient(patient));
  }

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public Patient getPatientById(@PathVariable Long id) {
	Patient data = patientService.getPatientById(id);
    if(data!=null) {
    	return data;
    }
    else {
    	throw new BadRequestException("Bad Request");
    } 
  }
}
