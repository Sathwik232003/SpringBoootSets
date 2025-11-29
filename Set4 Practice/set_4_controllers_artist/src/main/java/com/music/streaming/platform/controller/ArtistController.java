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

import com.music.streaming.platform.dto.ArtistRequest;
import com.music.streaming.platform.model.Artist;
import com.music.streaming.platform.service.ArtistService;

@RestController
@RequestMapping("/music/platform/v1/artists")
public class ArtistController {
	
	private ArtistService artistService;

	public ArtistController(ArtistService artistService) {
		this.artistService = artistService;
	}
	
	@PostMapping()
	public ResponseEntity<?> addArtist(@RequestBody ArtistRequest artist){
		Artist newArtist = artistService.createArtist(artist);
		return ResponseEntity.status(200).body(newArtist);
	}
	
	@GetMapping
	public ResponseEntity<?> getAllArtist(){
		return ResponseEntity.status(200).body(artistService.getAllArtists());
	}
	
	@GetMapping("/{artistId}")
	public ResponseEntity<?> getArtistById(@PathVariable("artistId") Long id){
		Artist artist = artistService.getArtistById(id);
		return ResponseEntity.status(200).body(artist);
	}
	
	@PutMapping("/{artistId}")
	public ResponseEntity<?> updateArtistById(@PathVariable("artistId") Long id,@RequestBody ArtistRequest artist){
		Artist newArtist = artistService.updateArtist(id, artist);
		return ResponseEntity.status(200).body(newArtist);
	}
	
	@DeleteMapping("/{artistId}")
	public ResponseEntity<?> deleteArtistById(@PathVariable("artistId") Long id){
			artistService.deleteArtist(id);
			return ResponseEntity.status(204).build();
	}
	
	
}

