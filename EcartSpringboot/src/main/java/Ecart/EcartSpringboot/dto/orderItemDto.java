package Ecart.EcartSpringboot.dto;

import Ecart.EcartSpringboot.entity.Product;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class orderItemDto {
	
	private String name;
	private Integer price;
	private Integer quantity;
	private String image;
	private Integer productId;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getPrice() {
		return price;
	}
	public void setPrice(Integer price) {
		this.price = price;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public Integer getProductId() {
		return productId;
	}
	public void setProductId(Integer productId) {
		this.productId = productId;
	}
	
	
	
}
