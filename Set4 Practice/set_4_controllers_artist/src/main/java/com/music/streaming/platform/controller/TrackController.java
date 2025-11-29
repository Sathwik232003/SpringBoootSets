package com.music.streaming.platform.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.music.streaming.platform.dto.TrackRequest;
import com.music.streaming.platform.service.TrackService;

@RestController
@RequestMapping("/music/platform/v1/tracks")
public class TrackController {
	
	private TrackService trackService;

	public TrackController(TrackService trackService) {
		this.trackService = trackService;
	}
	
	
	@PostMapping()
	public ResponseEntity<?> addTrack(@RequestBody TrackRequest trackReq){
		return ResponseEntity.status(HttpStatus.OK).body(trackService.createTrack(trackReq));
	}
	
	@GetMapping()
	public ResponseEntity<?> getAllTracks(){
		return ResponseEntity.status(200).body(trackService.getAllTracks());
	}
	
	@GetMapping("/{trackId}")
	public ResponseEntity<?> getTrackById(@PathVariable("trackId") Long id){
		return ResponseEntity.status(200).body(trackService.getTrackById(id));
	}
	
	@PutMapping("/{trackId}")
	public ResponseEntity<?> updateTrackById(@PathVariable("trackId") Long id,@RequestBody TrackRequest trackRequest){
		return ResponseEntity.status(200).body(trackService.updateTrack(id, trackRequest));
	}
	
	@DeleteMapping("/{trackId}")
	public ResponseEntity<?> deleteById(@PathVariable("trackId") Long id){
		trackService.deleteTrack(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	
}
