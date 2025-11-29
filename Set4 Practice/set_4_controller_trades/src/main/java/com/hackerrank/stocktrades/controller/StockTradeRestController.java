package com.hackerrank.stocktrades.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.stocktrades.model.StockTrade;
import com.hackerrank.stocktrades.repository.StockTradeRepository;

@RestController
public class StockTradeRestController {
	
	private StockTradeRepository repo;

	public StockTradeRestController(StockTradeRepository repo) {
		this.repo = repo;
	}
	
	@PostMapping("/trades")
	public ResponseEntity<?> addTrade(@RequestBody StockTrade trade){
		return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(trade));
	}
	
	@GetMapping("/trades")
	public ResponseEntity<?> getTrade(){
		return ResponseEntity.status(HttpStatus.OK).body(repo.findAll());
	}
	
	@GetMapping("/trades/{id}")
	public ResponseEntity<?> getTradeById(@PathVariable Integer id){
		StockTrade trade = repo.findById(id).orElse(null);
		if(trade==null) {
			return ResponseEntity.status(404).build();
		}
		return ResponseEntity.status(200).body(trade);
	}
	
	
	
}
