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

import com.mallu.entity.Product;
import com.mallu.service.ProductService;

@RestController
@RequestMapping("/api2")
public class ProductController {

	@Autowired
	private ProductService pService;

	@GetMapping("/ping")
	public String ping() {
		return "Product API is working properly...!!!";
	}

	@PostMapping("/saveProduct")
	public ResponseEntity<?> saveProduct(@RequestBody Product product) {
		return new ResponseEntity<>(pService.saveProduct(product), HttpStatus.CREATED);
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<?> saveAllProduct(@RequestBody List<Product> product) {
		return new ResponseEntity<>(pService.saveAllProduct(product), HttpStatus.CREATED);
	}
	

	@GetMapping("/allProduct")
	public ResponseEntity<?> getAllProduct() {
		return new ResponseEntity<>(pService.getAllProduct(), HttpStatus.OK);
	}

	@GetMapping("/product/{id}")
	public ResponseEntity<?> getProductById(@PathVariable Integer id) {
		return new ResponseEntity<>(pService.getProductById(id), HttpStatus.OK);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateProduct(@RequestBody Product product, @PathVariable Integer id) {
		return new ResponseEntity<>(pService.updateProduct(product, id), HttpStatus.CREATED);
	}

	@DeleteMapping("delete/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable Integer id) {
		return new ResponseEntity<>(pService.deleteProduct(id), HttpStatus.OK);
	}

}
