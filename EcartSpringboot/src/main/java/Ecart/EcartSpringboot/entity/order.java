package Ecart.EcartSpringboot.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class order {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "order_id")
	private List<orderItem> orderItems = new ArrayList<orderItem>();
	
	private Double totalItemAmount;
	private Double taxAmount;
	private Double totalAmount;
	private String status;
	private String ReferenceNo;
	
	public List<orderItem> getOrderItems() {
		return orderItems;
	}
	public void setOrderItems(List<orderItem> orderItems) {
		this.orderItems = orderItems;
	}
	public Double getTotalItemAmount() {
		return totalItemAmount;
	}
	public void setTotalItemAmount(Double totalItemAmount) {
		this.totalItemAmount = totalItemAmount;
	}
	public Double getTaxAmount() {
		return taxAmount;
	}
	public void setTaxAmount(Double taxAmount) {
		this.taxAmount = taxAmount;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getReferenceNo() {
		return ReferenceNo;
	}
	public void setReferenceNo(String referenceNo) {
		ReferenceNo = referenceNo;
	}
	public order(List<orderItem> orderItems, Double totalItemAmount, Double taxAmount, Double totalAmount, String status,
			String ReferenceNo) {
		super();
		this.orderItems = orderItems;
		this.totalItemAmount = totalItemAmount;
		this.taxAmount = taxAmount;
		this.totalAmount = totalAmount;
		this.status = status;
		this.ReferenceNo = ReferenceNo;
	}
	public order() {
		super();
		
	}
	@Override
	public String toString() {
		return "order [id=" + id + ", orderItems=" + orderItems + ", totalItemAmount=" + totalItemAmount
				+ ", taxAmount=" + taxAmount + ", totalAmount=" + totalAmount + ", status=" + status + ", ReferenceNo="
				+ ReferenceNo + "]";
	}
	
	
	
	
	
}
