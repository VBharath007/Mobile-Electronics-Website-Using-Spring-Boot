package Ecart.EcartSpringboot.repository;

import java.awt.print.Pageable;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import Ecart.EcartSpringboot.entity.Product;

@Repository
public interface productsRepository extends JpaRepository<Product,Integer> {

	
	  List<Product> findByPriceGreaterThan(Integer price);
	  List<Product> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name,String Description);
	  List<Product> findByCategoryContainingAllIgnoreCase(String category);
	  List<Product> findByPriceIsLessThanEqual(Integer price);
	 

}
