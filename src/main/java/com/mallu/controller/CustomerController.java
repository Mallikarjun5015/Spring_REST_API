package com.mallu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.mallu.entity.Customer;
import com.mallu.entity.Orders;
import com.mallu.service.CustomerService;


@RestController
@RequestMapping("/api1")
public class CustomerController {

	@Autowired
	private CustomerService cservice;

	@GetMapping("/ping")
	public String ping() {
		return "Customer API is working properly...!!!";
	}

	@PostMapping("/saveCustomer")
	public ResponseEntity<?> saveCustomer(@RequestBody Customer customer ) {
		
		return new ResponseEntity<>(cservice.saveCustomer(customer), HttpStatus.CREATED);
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<?> saveAllCustomer(@RequestBody List<Customer> customer) {
		return new ResponseEntity<>(cservice.saveCustomer(customer), HttpStatus.CREATED);
	}

	@GetMapping("/allCustomer")
	public ResponseEntity<?> getAllCustomer() {
		return new ResponseEntity<>(cservice.getAllCustomer(), HttpStatus.OK);
	}
	
	@GetMapping("/customer/{id}")
	public ResponseEntity<?> getCustomerById(@PathVariable Integer id) {
		return new ResponseEntity<>(cservice.getCustomerById(id), HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateCustomer(@RequestBody Customer customer,@PathVariable Integer id) {
		return new ResponseEntity<>(cservice.updateCustomer(customer,id), HttpStatus.CREATED);
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<?> deleteCustomer(@PathVariable Integer id) {
		return new ResponseEntity<>(cservice.deleteCustomer(id), HttpStatus.OK);
	}
}
