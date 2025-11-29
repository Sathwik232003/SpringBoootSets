package com.music.track.controller;

import com.music.track.dto.TrackRequest;
import com.music.track.model.Track;
import com.music.track.service.TrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("music/platform/v1/tracks")
public class TrackController {

    private final TrackService trackService;
    @Autowired
    public TrackController(TrackService trackService) {
        this.trackService = trackService;
    }
    /**
     * Create a track
     * @param trackRequest
     * @return
     */
    @PostMapping()
    public ResponseEntity<Track> createTrack(@RequestBody TrackRequest trackRequest){
        return ResponseEntity.status(201).body(trackService.createTrack(trackRequest));
    }
    /**
     * Get all tracks
     * @return
     */
    @GetMapping()
    public ResponseEntity<List<Track>> getAllTracks(){
        return ResponseEntity.status(200).body(trackService.getAllTracks());
    }
    /**
     * Delete a track
     * @param trackId
     * @return
     */
    @DeleteMapping("/{trackId}")
    public ResponseEntity<Void> deleteTrack(@PathVariable Long trackId){
    	if(trackService.deleteTrack(trackId)){
    		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    	}
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    /**
     * Get Track sorted
     * @return
     */

	@GetMapping("/sorted")
	public ResponseEntity<List<Track>> getTracksSorted() {
	    List<Track> sortedList = trackService.getAllTracks()
	        .stream()
	        .sorted(Comparator.comparing(Track::getTitle)) // Sort by title ascending
	        .collect(Collectors.toList());
	
	    return ResponseEntity.ok(sortedList); // Return 200 OK with sorted list
}

}
