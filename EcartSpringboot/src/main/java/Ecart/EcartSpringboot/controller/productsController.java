package Ecart.EcartSpringboot.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Ecart.EcartSpringboot.entity.Product;
import Ecart.EcartSpringboot.service.productsService;


@RestController
@RequestMapping("/api/Products")
public class productsController {
	
	@Autowired
	private  productsService productsservice;
	
	
	public productsController(productsService productsservice) {
		super();
		this.productsservice = productsservice;
	}

	@PostMapping("/createProduct")
	public Product createProduct(@RequestBody Product product) {
		return productsservice.createProduct(product);
	}
	
	@GetMapping("")
	public Map<String,Object> getAllProduct(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size) {
		return productsservice.getAllProduct(page,size);
	}
	
	@GetMapping("/{id}")
	public Product getSingleProduct(@PathVariable Integer id) {
		return productsservice.getSingleProduct(id);
	}
	
	@PutMapping("/upadetProduct/{id}")
	public Product upadteProduct(@PathVariable Integer id,@RequestBody Product product) {
		return productsservice.updateProduct(id, product);
	}
	
	@DeleteMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable Integer id) {
		 productsservice.deleteProduct(id);
		return "product id deleted Successfully" +id;
	}
	
	@GetMapping("/search")
	public List<Product> searchProducts(@RequestParam String category) {
	    return productsservice.searchProducts(category);
	}
	
	@GetMapping("/name")
	public List<Product> searchProductName(@RequestParam String name) {
		return productsservice.searchProductName(name);
	}
	
	@GetMapping("/price")
	public List<Product> searchProductMinPrices(@RequestParam Integer price) {
		return productsservice.searchProductMinPrice(price);
	}
	
	@GetMapping("/maxprice")
	public List<Product> searchProductManPrices(@RequestParam Integer price) {
		return productsservice.searchProductMaxPrice(price);
	}
	
}
