package com.example.productmanagement.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.example.productmanagement.dto.ProductRequest;
import com.example.productmanagement.dto.ProductResponse;
import com.example.productmanagement.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired private ProductService productService;
	
	
	@PostMapping
	public ResponseEntity<ProductResponse> saveProduct(@RequestBody @Valid ProductRequest productRequest)
	{
		
		ProductResponse productResponse = productService.saveProduct(productRequest);
		return new ResponseEntity<>(productResponse, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable("id") Long id)
	{
        ProductResponse productResponse =	productService.getProduct(id);
		return ResponseEntity.status(HttpStatus.OK).body(productResponse);
	}

	@GetMapping
	public List<ProductResponse> fetchAllProducts(
	      @RequestParam(required = false, defaultValue = "0") int pageNo,
	      @RequestParam(required = false, defaultValue = "10") int pageSize,
	      @RequestParam(required = false, defaultValue = "name") String sortBy,
	      @RequestParam(required = false, defaultValue = "ASC") String sortDir
	) {
	    Sort sort = sortDir.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
	    Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

	    return productService.fetchAllProducts(pageable);
	}
	
	@GetMapping("/price")
	public ResponseEntity<List<ProductResponse>> fetchAllByOrderPriceAsc()
	{
		List<ProductResponse> productsByOrders = productService.fetchAllByOrderPriceAsc();
		return ResponseEntity.status(HttpStatus.OK).body(productsByOrders);
	}
	
	@GetMapping("/category")
	public List<ProductResponse> getProductsByCategory(
			
			@RequestParam String category,
			@RequestParam(required = false, defaultValue = "0") int pageNo,
			@RequestParam(required = false, defaultValue = "10") int pageSize,
			@RequestParam(required = false, defaultValue = "name") String sortBy,
			@RequestParam(required = false, defaultValue = "ASC") String sortDir
			
			)
	{
		Sort sort = sortDir.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		 
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
		
		List<ProductResponse> products = productService.getProductsByCategory(category, pageable);
		
		return products;
	}

}
