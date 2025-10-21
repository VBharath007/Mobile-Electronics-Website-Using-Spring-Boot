package Ecart.EcartSpringboot.service;

import java.awt.print.Pageable;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import Ecart.EcartSpringboot.dto.ProductDto;
import Ecart.EcartSpringboot.dto.ProductReviewDto;
import Ecart.EcartSpringboot.dto.ProductImageDto;
import Ecart.EcartSpringboot.entity.Product;
import Ecart.EcartSpringboot.entity.ProductReview;
import Ecart.EcartSpringboot.repository.productsRepository;
import Ecart.EcartSpringboot.repository.productsReviewRepository;


@Service
public class productsService {
	
	@Autowired
	private  productsRepository productsRepository ;
    
	@Autowired
	private  productsReviewRepository productsReviewRepository ;
	
	public productsService(productsRepository productsRepository) {
		this.productsRepository = productsRepository;
	}
	
	public Product createProduct(Product product ) {
		return productsRepository.save(product);
	}
	
	public Map<String, Object> getAllProduct(int page,int size) {
		PageRequest pageable =  PageRequest.of(page, size);
		Page<Product> product =  productsRepository.findAll(pageable);
		List<ProductDto> productDto = product.stream().map(this::convertToDto).collect(Collectors.toList());
		Map<String,Object> response = new HashMap<>();
		response.put("products", productDto);
		response.put("total all element ", product.getTotalElements());
		return response;
	}
	
	public ProductDto convertToDto(Product product) {
		ProductDto productdto = new ProductDto();
			
		productdto.setId(product.getId());
		productdto.setName(product.getName());
		productdto.setPrice(product.getPrice());
		productdto.setDescription(product.getDescription());
		productdto.setCategory(product.getCategory());
		productdto.setNumofreviews(product.getNumofreviews());
		productdto.setRating(product.getRating());
		productdto.setSeller(product.getSeller());
		productdto.setStock(product.getStock());
		
		
		List<ProductReviewDto> reviewDtos = product.getReviews().stream().map(review -> {
		    ProductReviewDto reviewDto = new ProductReviewDto(); 
		    reviewDto.setProductId(review.getId());
		    reviewDto.setComment(review.getComment());
		    reviewDto.setRating(review.getRating());
		    return reviewDto;
		    
		}).collect(Collectors.toList());
		
		productdto.setReviews(reviewDtos);

		List<ProductImageDto> imageDtos = product.getImages().stream().map(image -> {
			
			ProductImageDto imageDto = new ProductImageDto(); 
			imageDto.setUrl(image.getUrl());
		    return imageDto;
		    
		}).collect(Collectors.toList());
		
		productdto.setImages(imageDtos);
		
		return productdto;
		
	}
	
	public Product getSingleProduct(Integer id) {
		return productsRepository.findById(id).get();
	}
	
	public Product updateProduct(Integer id,Product product) {
		Product oldproduct = productsRepository.findById(id).get();
		oldproduct.setName(product.getName());
		oldproduct.setPrice(product.getPrice());
		oldproduct.setDescription(product.getDescription());
		oldproduct.setNumofreviews(product.getNumofreviews());
		oldproduct.setRating(product.getRating());
		oldproduct.setSeller(product.getSeller());
		oldproduct.setStock(product.getStock());
		
		return productsRepository.save(oldproduct);
	}
	
	public void deleteProduct(Integer id) {
		productsRepository.deleteById(id);
	}
	
	
	public List<Product> searchProducts(String category) {
	    return productsRepository.findByCategoryContainingAllIgnoreCase(category);
	}
	
	
	public List<Product> searchProductName(String name) {
		return productsRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(name,name);
	}
	
	public List<Product> searchProductMinPrice(Integer price) {
		return productsRepository.findByPriceIsLessThanEqual(price);
	}

	public List<Product> searchProductMaxPrice(Integer price) {
		return productsRepository.findByPriceGreaterThan(price);
	}

	public void addReview(ProductReviewDto reviewDto) {
		
	 Product product =productsRepository.findById(reviewDto.getProductId()).orElseThrow(() -> new RuntimeException( "Product not found"));
	 
	 ProductReview review = new ProductReview();
	 
	 review.setComment(reviewDto.getComment());
	 review.setRating(reviewDto.getRating());
	 
	 review.setProduct(product);
	 
	 productsReviewRepository.save(review); 
		
	}
	
}
