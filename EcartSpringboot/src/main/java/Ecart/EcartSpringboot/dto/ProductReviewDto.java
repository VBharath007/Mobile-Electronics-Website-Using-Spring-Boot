package Ecart.EcartSpringboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductReviewDto {
	
	@NotNull(message = "Product ID is Requierd ")
	private Integer productId;
	
	@NotBlank(message = "comment cannot be blank ")
	private String comment;
	
	@NotNull(message = "Rating is Requierd")
	private String rating;

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}


	
	
	
}
