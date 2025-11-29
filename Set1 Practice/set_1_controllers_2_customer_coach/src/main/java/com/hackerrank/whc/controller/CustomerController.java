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

import com.hackerrank.whc.model.Customer;
import com.hackerrank.whc.repository.CustomerRepository;

@RestController
public class CustomerController {

    final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    
    @PostMapping("/api/customer")
    public ResponseEntity<?> addCustomer(@RequestBody Customer customer){
    	return ResponseEntity.status(HttpStatus.CREATED).body(customerRepository.save(customer));
    }
    
    @GetMapping("/api/customer")
    public List<Customer> getCustomers(){
    	List<Customer> customers = customerRepository.findAll(Sort.by("id").ascending());
    	return customers;
    }
    
    @GetMapping("/api/customer/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable int id){
    	Customer cust = customerRepository.findById(id).orElse(null);
    	if(cust==null) {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	}
    	return ResponseEntity.status(HttpStatus.OK).body(cust);
    }
}
