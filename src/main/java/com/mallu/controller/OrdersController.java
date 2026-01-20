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

import com.mallu.entity.Orders;
import com.mallu.entity.Product;
import com.mallu.service.OrderService;


@RestController
@RequestMapping("/api3")
public class OrdersController {
	
	@Autowired
	private OrderService oservice;
	
	@GetMapping("/ping")
	public String ping() {
		return "Order API is working properly...!!!";
	}
	
	@PostMapping("/saveOrder")
	public ResponseEntity<?> saveOder(@RequestBody Orders order){
		return new ResponseEntity<>(oservice.saveOrder(order),HttpStatus.CREATED);	
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<?> saveAllOrder(@RequestBody List<Orders> order) {
		return new ResponseEntity<>(oservice.saveOrders(order), HttpStatus.CREATED);
	}
	
	@GetMapping("/allOrder")
	public ResponseEntity<?> getAllOrder() {
		return new ResponseEntity<>(oservice.getAllOrder(), HttpStatus.OK);
	}
	
	@GetMapping("/Order/{id}")
	public ResponseEntity<?> getOrderById(@PathVariable Integer id) {
		return new ResponseEntity<>(oservice.getOrderById(id), HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateOrder(@RequestBody Orders order,@PathVariable Integer id) {
		return new ResponseEntity<>(oservice.updateOrder(order,id), HttpStatus.CREATED);
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<?> deleteOorder(@PathVariable Integer id) {
		return new ResponseEntity<>(oservice.deleteOrder(id), HttpStatus.OK);
	}

}
