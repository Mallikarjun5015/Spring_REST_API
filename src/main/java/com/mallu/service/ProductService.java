package com.mallu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mallu.entity.Product;
import com.mallu.repo.CustomerRepository;
import com.mallu.repo.OrderRepository;
import com.mallu.repo.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository prepo;

	public Product saveProduct(Product product) {
		return prepo.save(product);
	}
	
	public List<Product> saveAllProduct(List<Product> product) {
		return prepo.saveAll(product);
	}

	public List<Product> getAllProduct() {
		return prepo.findAll();
	}

	public Product getProductById(Integer id) {
		return prepo.findById(id).orElse(null);
	}

	public Product updateProduct(Product product, Integer id) {
		
		Product oldProduct = prepo.findById(id).orElse(null);
		
		oldProduct.setPName(product.getPName());
		oldProduct.setPrice(product.getPrice());
		oldProduct.setStock(product.getStock());
		
		return prepo.save(oldProduct);
	}

	public String deleteProduct(Integer id) {
		prepo.deleteById(id);
		return "Product Deleted...!!";
	}


}
