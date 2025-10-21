package Ecart.EcartSpringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Ecart.EcartSpringboot.service.productsService;
import jakarta.validation.Valid;
import Ecart.EcartSpringboot.dto.ProductReviewDto;

@RestController
@RequestMapping("/api/Products")
public class productReviewController {
	
	@Autowired
	private productsService productsService; 

	@PostMapping("/Reviews")
	public ResponseEntity<String> addReview(@RequestBody @Valid ProductReviewDto reviewDto){
		productsService.addReview(reviewDto);
		return ResponseEntity.status(HttpStatus.CREATED).body("review is created");
		
	}
}
