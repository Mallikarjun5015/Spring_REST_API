package com.mallu;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.mallu.entity.Customer;
import com.mallu.entity.Orders;
import com.mallu.entity.Product;
import com.mallu.repo.CustomerRepository;
import com.mallu.repo.OrderRepository;
import com.mallu.repo.ProductRepository;

@SpringBootApplication
public class Demo07Application {

	public static void main(String[] args) { SpringApplication.run(Demo07Application.class, args);}

	@Bean
	public CommandLineRunner product(ProductRepository prepo) {
		return args -> {
			// Product p = new Product(null,"Cake",250.0,5);
			// prepo.save(p);

			// System.out.println("Objects saved suceessfully");
		};}

	@Bean
	public CommandLineRunner customer(CustomerRepository crepo) {
		return args -> {
//			Customer c = new Customer(null,"Mallikarjun","mallu123@gmail.com",8080809090L);
//			crepo.save(c);
//			
//			System.out.println("Objects saved suceessfully");
		};}

	@Bean
	public CommandLineRunner orders(ProductRepository prepo,CustomerRepository crepo,OrderRepository orepo) {
		return args->{
			Product p = prepo.findById(1).orElse(null);
			Customer c = crepo.findById(1).orElse(null);
//			Orders o = new Orders(null,p,c,4,LocalDate.now());
//			orepo.save(o);
			System.out.println("Order saved suceessfully");
		};
	}
}
