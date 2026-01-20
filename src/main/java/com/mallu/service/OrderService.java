package com.mallu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mallu.entity.Orders;
import com.mallu.repo.OrderRepository;


@Service
public class OrderService {

	@Autowired
	private OrderRepository orepo;

	public Orders saveOrder(Orders order) {
		return orepo.save(order);
	}
	
	public List<Orders> saveOrders(List<Orders> order) {
		return orepo.saveAll(order);
	}

	public List<Orders> getAllOrder() {
		return orepo.findAll();
	}

	public Orders getOrderById(Integer id) {
		return orepo.findById(id).orElse(null);
	}

	public Orders updateOrder(Orders order, Integer id) {
		
		Orders oldOrder = orepo.findById(id).get();
		
		oldOrder.setCid(order.getCid());
		oldOrder.setPId(order.getPId());
		oldOrder.setQuantity(order.getQuantity());
		oldOrder.setOrderDate(order.getOrderDate());
		
		return orepo.save(oldOrder);
	}

	public String deleteOrder(Integer id) {
		orepo.deleteById(id);
		return "Order with "+id+" id deleted...!!";
	}

}
