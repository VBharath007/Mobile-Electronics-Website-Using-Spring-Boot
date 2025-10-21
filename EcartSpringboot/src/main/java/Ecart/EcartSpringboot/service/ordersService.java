package Ecart.EcartSpringboot.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Ecart.EcartSpringboot.dto.createOrderRequest;
import Ecart.EcartSpringboot.dto.orderItemDto;
import Ecart.EcartSpringboot.entity.Product;
import Ecart.EcartSpringboot.entity.order;
import Ecart.EcartSpringboot.entity.orderItem;
import Ecart.EcartSpringboot.repository.ordersRespository;
import Ecart.EcartSpringboot.repository.productsRepository;

@Service
public class ordersService {
	
	@Autowired
	private productsRepository productsRepository;
	
	@Autowired
	private ordersRespository ordersRespo;
	
	public order createOrder(createOrderRequest orderRequest) {
		order orders = new order();
		
		orders.setStatus("pending");
		
		double totalItemAmount = 0 ;
		
		for(orderItemDto item : orderRequest.getOrderItems()) {
			orderItem orderitem = new orderItem();
			
			orderitem.setName(item.getName());
			orderitem.setPrice(item.getPrice());
			orderitem.setQuantity(item.getQuantity());
			orderitem.setImage(item.getImage());
			
			Product product = productsRepository.findById(item.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
			
			orderitem.setProduct(product);
			
			totalItemAmount +=  item.getPrice() * item.getQuantity();
		
			orders.getOrderItems().add(orderitem);
			
		}
		
		orders.setTotalItemAmount(totalItemAmount);
		
		double totalAmount =0;
		double taxAmount = 10;
		
		totalAmount = totalItemAmount + taxAmount;
		orders.setTotalAmount(totalAmount);
		orders.setTaxAmount(taxAmount);
		orders.setReferenceNo(UUID.randomUUID().toString());
		
		
		return ordersRespo.save(orders);
		
	}
	
}
