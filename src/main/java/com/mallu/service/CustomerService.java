package com.mallu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mallu.entity.Customer;
import com.mallu.repo.CustomerRepository;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepository crepo;
	
	public List<Customer> fetchAll() {
		
		return crepo.findAll();
	}

	public Customer saveCustomer(Customer customer) {
		return crepo.save(customer);
	}

	public List<Customer> saveCustomer(List<Customer> customer) {
		return crepo.saveAll(customer);
	}	
	
	public List<Customer> getAllCustomer() {
		return crepo.findAll();
	}

	public Customer getCustomerById(Integer id) {
		return crepo.findById(id).orElse(null);
	}

	public Customer updateCustomer(Customer customer, Integer id) {
		
		Customer oldCustomer = crepo.findById(id).get();
		
		oldCustomer.setName(customer.getName());
		oldCustomer.setEmail(customer.getEmail());
		oldCustomer.setPhone(customer.getPhone());
		
		return crepo.save(oldCustomer);
	}

	public String deleteCustomer(Integer id) {
		crepo.deleteById(id);
		return "Customer with "+id+" deleted..!!";
	}

}
