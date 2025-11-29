package com.music.streaming.platform.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.music.streaming.platform.dto.PlayListRequest;
import com.music.streaming.platform.service.PlayListService;

@RestController
@RequestMapping("/music/platform/v1/playlists")
public class PlayListController {
	
	private PlayListService playService;

	public PlayListController(PlayListService playService) {
		this.playService = playService;
	}
	
	@PostMapping()
	public ResponseEntity<?> addPlayList(@RequestBody PlayListRequest playRequest){
		return ResponseEntity.status(HttpStatus.OK).body(playService.createPlayList(playRequest));
	}
	
	@GetMapping("/{artistId}")
	public ResponseEntity<?> getPlayById(@PathVariable("artistId") Long id){
		return ResponseEntity.status(HttpStatus.OK).body(playService.getPlayListById(id));
	}
	
	@DeleteMapping("/{artistId}")
	public ResponseEntity<?> deletePlayById(@PathVariable("artistId") Long id){
		playService.deletePlayList(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
}
