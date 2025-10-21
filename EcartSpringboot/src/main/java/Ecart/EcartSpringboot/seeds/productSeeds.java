package Ecart.EcartSpringboot.seeds;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;

import Ecart.EcartSpringboot.entity.Product;

import Ecart.EcartSpringboot.repository.productsRepository;

@Controller
public class productSeeds implements CommandLineRunner {
	
	@Autowired
	private productsRepository productsRepository;
	
	@Override
	public void run(String... args) throws Exception {
		if(productsRepository.count() == 0) {
			List<Product> demoProduct = List.of(
					new Product(null, "Apple iPhone 17 Pro Max", 2000, "Smartphone with Apple A17 Pro chip", "Smartphone", 4.8, "Apple Store", 10, List.of("/products/1.jpg")),
					new Product(null, "Samsung Galaxy S25 Ultra", 1800, "Flagship smartphone with quad camera", "Smartphone", 4.7, "Samsung Store", 15, List.of("/products/2.jpg")),
					new Product(null, "Google Pixel 10 Pro", 1500, "Pure Android with AI features", "Smartphone", 4.6, "Google Store", 12, List.of("/products/3.jpg")),
					new Product(null, "OnePlus 13 Pro", 1300, "Fast performance with OxygenOS", "Smartphone", 4.5, "OnePlus Store", 20, List.of("/products/4.jpg")),
					new Product(null, "Sony WH-1000XM6", 600, "Noise cancelling wireless headphones", "Headphones", 4.9, "Sony Store", 30, List.of("/products/5.jpg")),
					new Product(null, "MacBook Pro 16", 3200, "Laptop with M3 Pro chip", "Laptop", 4.8, "Apple Store", 8, List.of("/products/6.jpg")),
					new Product(null, "Dell XPS 15", 2500, "High performance ultrabook", "Laptop", 4.7, "Dell Store", 10, List.of("/products/7.jpg")),
					new Product(null, "iPad Pro 13", 1400, "Tablet with M3 chip", "Tablet", 4.6, "Apple Store", 18, List.of("/products/8.jpg")),
					new Product(null, "Nintendo Switch 2", 700, "Next-gen hybrid gaming console", "Gaming Console", 4.8, "Nintendo Store", 25, List.of("/products/9.jpg")),
					new Product(null, "Sony PlayStation 6", 800, "Next-gen gaming console with 8K support", "Gaming Console", 4.9, "Sony Store", 22, List.of("/products/10.jpg"))
			);
			
			productsRepository.saveAll(demoProduct);
			System.out.println("seeded demo products ");
			
		}else {
			System.out.println("Seeds already exits!");
		}
	}

}
