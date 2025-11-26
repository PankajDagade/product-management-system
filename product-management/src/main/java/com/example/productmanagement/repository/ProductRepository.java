package com.example.productmanagement.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;



import com.example.productmanagement.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	

	@Query("SELECT p FROM Product p ORDER BY p.price ASC")
	List<Product> findAllByOrderPriceAsc();

	Page<Product> findByCategory(String category, Pageable pageable);

	
 
	
}
