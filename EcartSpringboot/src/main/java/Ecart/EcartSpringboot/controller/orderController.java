package Ecart.EcartSpringboot.controller;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import Ecart.EcartSpringboot.dto.createOrderRequest;
import Ecart.EcartSpringboot.entity.order;
import Ecart.EcartSpringboot.service.ordersService;

@RestController
@RequestMapping("/api/orders")
public class orderController {
	
	@Autowired
	private ordersService odersService;

	@PostMapping
	public ResponseEntity<order> createOrder(@RequestBody createOrderRequest orderRequest) {
		order order = odersService.createOrder(orderRequest);
		
		ObjectMapper mapper = new ObjectMapper();
		try {
		    String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(order.getOrderItems());
		    System.out.println(json);
		} catch (Exception e) {
		    e.printStackTrace();
		}
		System.out.println(3+2);
		
		return ResponseEntity.ok(order);
	}
	
}
