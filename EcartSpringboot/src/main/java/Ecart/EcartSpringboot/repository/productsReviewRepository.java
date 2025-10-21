package Ecart.EcartSpringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Ecart.EcartSpringboot.entity.Product;
import Ecart.EcartSpringboot.entity.ProductReview;

public interface productsReviewRepository extends JpaRepository<ProductReview,Integer>{

}
