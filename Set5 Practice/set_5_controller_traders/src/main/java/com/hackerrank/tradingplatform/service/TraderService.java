package com.hackerrank.tradingplatform.service;

import com.hackerrank.tradingplatform.dto.AddMoneyTraderDTO;
import com.hackerrank.tradingplatform.dto.UpdateTraderDTO;
import com.hackerrank.tradingplatform.model.Trader;
import com.hackerrank.tradingplatform.repository.TraderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class TraderService {
    @Autowired
    private TraderRepository traderRepository;

    public void registerTrader(Trader trader) {
        traderRepository.save(trader);
    }

    public Trader getTraderById(Long id) {
        return traderRepository.findById(id).get();
    }

    public Trader getTraderByEmail(String email) {
        return traderRepository.findByEmail(email).orElse(null);
    }

    public List<Trader> getAllTraders() {
        return traderRepository.findAll(Sort.by("id").ascending());
    }

    public void updateTrader(UpdateTraderDTO trader) {
    	Trader existingTrader = traderRepository.findByEmail(trader.getEmail())
    	        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    	
    	existingTrader.setName(trader.getName());
        traderRepository.save(existingTrader);
    }

	public void addMoney(AddMoneyTraderDTO trader) {
	    Trader existingTrader = traderRepository.findByEmail(trader.getEmail())
	        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	    
	    existingTrader.setBalance(existingTrader.getBalance() + trader.getAmount());
	
	    traderRepository.save(existingTrader);
	}

}
