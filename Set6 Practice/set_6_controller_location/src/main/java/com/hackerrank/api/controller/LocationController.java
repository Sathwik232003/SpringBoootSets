package com.hackerrank.api.controller;

import com.hackerrank.api.model.Location;
import com.hackerrank.api.repository.LocationRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/api")
public class LocationController {
  private final LocationRepository locationRepository;

  public LocationController(LocationRepository locationRepository) {
    this.locationRepository = locationRepository;
  }


  //1. POST
  @RequestMapping(value = "/location", method = RequestMethod.POST)
  public ResponseEntity<Location> addRecord(@RequestBody Location newRecord) {
    if (newRecord.getId() != null) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
    Location createRecord = locationRepository.save(newRecord);
    return ResponseEntity.status(HttpStatus.CREATED).body(createRecord);
  }

  //2. GET by Id
  @RequestMapping(value = "/location/{id}", method = RequestMethod.GET)
  public ResponseEntity<Location> getRecordsById(@PathVariable Integer id) {
	  Location data = locationRepository.findById(id).orElse(null);
    if (data!=null) {
      return ResponseEntity.status(HttpStatus.OK).body(data); 
    } else if(data==null){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
  }

  //3. GET
  @RequestMapping(value = "/location", method = RequestMethod.GET)
  public ResponseEntity<List<Location>> getRecords() {
    List<Location> data = locationRepository.findAll();
    return new ResponseEntity<>(data, HttpStatus.OK);
  }
}
