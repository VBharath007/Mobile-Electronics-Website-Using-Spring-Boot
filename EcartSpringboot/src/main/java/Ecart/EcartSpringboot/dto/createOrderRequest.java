package Ecart.EcartSpringboot.dto;

import java.util.ArrayList;
import java.util.List;

public class createOrderRequest {
	
	private List<orderItemDto> orderItems;

	public List<orderItemDto> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<orderItemDto> orderItems) {
		this.orderItems = orderItems;
	}


}
