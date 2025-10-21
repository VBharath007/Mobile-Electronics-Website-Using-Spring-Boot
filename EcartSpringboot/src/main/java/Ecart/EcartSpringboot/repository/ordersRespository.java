package Ecart.EcartSpringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Ecart.EcartSpringboot.entity.order;

@Repository
public interface ordersRespository extends JpaRepository<order, Integer> {

}
