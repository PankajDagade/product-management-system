package com.example.productmanagement.service;




import java.util.List;

import org.springframework.data.domain.Pageable;

import com.example.productmanagement.dto.ProductRequest;
import com.example.productmanagement.dto.ProductResponse;

public interface ProductService {
	
	
	ProductResponse saveProduct(ProductRequest productRequest);
	
	ProductResponse getProduct(Long id);
    
	List<ProductResponse> fetchAllProducts(Pageable pageable);

	List<ProductResponse> fetchAllByOrderPriceAsc();

	List<ProductResponse> getProductsByCategory(String category, Pageable pageable);;
}
