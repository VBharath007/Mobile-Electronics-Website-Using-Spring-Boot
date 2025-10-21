package Ecart.EcartSpringboot.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class orderItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	private Integer price;
	private Integer quantity;
	private String image;
	
	 @ManyToOne
	 @JoinColumn(name = "order_id")
	 @JsonIgnore
	 private Product product;

	 public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	
	 
	 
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
	
	
	
	public orderItem(String name, Integer price, Integer quantity, String image, Product product) {
		super();
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.image = image;
		this.product = product;
	}
	
	public orderItem() {
		super();
	}
	@Override
	public String toString() {
		return "orderItem [id=" + id + ", name=" + name + ", price=" + price + ", quantity=" + quantity + ", image="
				+ image + ", product=" + product + "]";
	}

	
	
	
}
