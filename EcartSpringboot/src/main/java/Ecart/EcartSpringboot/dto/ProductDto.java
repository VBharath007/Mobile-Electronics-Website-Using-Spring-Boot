package Ecart.EcartSpringboot.dto;

import java.util.List;

import Ecart.EcartSpringboot.entity.ProductReview;

public class ProductDto {
		
		private Integer id; 
	
		private String name;
		
		private Integer price;
		
	
		private String description;
		
		private String category;

		public String getCategory() {
		    return category;
		}

		public void setCategory(String category) {
		    this.category = category;
		}

		private Double rating = 0.0;
		
		
		private String seller;
		
	
		private Integer stock;
		
		private Integer numofreviews = 0;

		private List<ProductImageDto> images;
		
		public List<ProductImageDto> getImages() {
			return images;
		}

		public void setImages(List<ProductImageDto> images) {
			this.images = images;
		}

		private List<ProductReviewDto> reviews;
		
		
		public List<ProductReviewDto> getReviews() {
			return reviews;
		}

		public void setReviews(List<ProductReviewDto> reviews) {
			this.reviews = reviews;
		}
		
		


		public Integer getId() {
			return id;
		}
		public void setId(Integer id) {
			this.id = id;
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
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public Double getRating() {
			return rating;
		}
		public void setRating(Double rating) {
			this.rating = rating;
		}
		public String getSeller() {
			return seller;
		}
		public void setSeller(String seller) {
			this.seller = seller;
		}
		public Integer getStock() {
			return stock;
		}
		public void setStock(Integer stock) {
			this.stock = stock;
		}
		public Integer getNumofreviews() {
			return numofreviews;
		}
		public void setNumofreviews(Integer numofreviews) {
			this.numofreviews = numofreviews;
		}
		
		
		public ProductDto(Integer id, String name, Integer price, String description, String category,  Double rating, String seller,
				Integer stock) {
			super();
			this.id = id;
			this.name = name;
			this.price = price;
			this.description = description;
			this.category = category;
			this.rating = rating;
			this.seller = seller;
			this.stock = stock;
		}
		
		public ProductDto() {
			super();
		}
		
		
		
		
}

