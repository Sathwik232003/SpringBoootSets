package com.artist.controller;

import com.artist.dto.ArtistRequest;
import com.artist.model.Artist;
import com.artist.service.ArtistService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/artists")
public class ArtistController {
    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    @PostMapping()
    public ResponseEntity<Artist> createPlayList(@RequestBody ArtistRequest artistRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(artistService.createArtist(artistRequest));
    }

    @GetMapping("/{artistId}")
    public ResponseEntity<Artist> getArtistById(@PathVariable Long artistId){
    	Artist ans = artistService.getArtistByID(artistId);
    	if(ans==null) {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	}
        return ResponseEntity.status(200).body(ans);
    }

    @GetMapping
    public ResponseEntity<List<Artist>> getAllArtists(){
        return ResponseEntity.status(200).body(artistService.getArtists());
    }

    @DeleteMapping("/{artistId}")
    public ResponseEntity<Void> deleteArtist(@PathVariable Long artistId){
//    	if(artistService.getArtistByID(artistId)==null) {
//    		ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//    	}
    	artistService.deleteArtist(artistId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
