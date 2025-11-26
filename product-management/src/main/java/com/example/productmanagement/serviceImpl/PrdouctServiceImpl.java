package com.example.productmanagement.serviceImpl;




import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.productmanagement.dto.ProductRequest;
import com.example.productmanagement.dto.ProductResponse;

import com.example.productmanagement.exception.ProductNotFoundException;
import com.example.productmanagement.model.Product;
import com.example.productmanagement.repository.ProductRepository;
import com.example.productmanagement.service.ProductService;

@Service
public class PrdouctServiceImpl implements ProductService {
	
	
	@Autowired private ProductRepository productRepository;

	@Override
	public ProductResponse saveProduct(ProductRequest productRequest) {
		
		Product product = new Product();
		
		BeanUtils.copyProperties(productRequest, product);
		
		Product savedProduct = productRepository.save(product);
		
		ProductResponse productResponse = new ProductResponse();
		
		 BeanUtils.copyProperties(savedProduct, productResponse);
		 
		 return productResponse;
	}

	@Override
	public ProductResponse getProduct(Long id) {
		
		Product products = productRepository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product id not found"));
		
		ProductResponse productResponse = new ProductResponse();
		
		BeanUtils.copyProperties(products,productResponse);
		
		return productResponse;
	}

	@Override
	public List<ProductResponse> fetchAllProducts(Pageable pageable) {
		List<Product> products = productRepository.findAll();
		
	  List<ProductResponse> fetchedAllProducts =	products.stream()
		        .map(prod -> {
		        	
		        	ProductResponse productResponse = new ProductResponse();
		        	
		        	BeanUtils.copyProperties(products, productResponse);
		        	
		        	return productResponse;
		        })
		        .collect(Collectors.toList());
		
		return fetchedAllProducts;
	}

	@Override
	public List<ProductResponse> fetchAllByOrderPriceAsc() {
		
		List<Product> products = productRepository.findAllByOrderPriceAsc();
		
		List<ProductResponse> productsByOrderPrice = products.stream()
		        .map(product -> {
		        	ProductResponse productResponse = new ProductResponse();
		        	
		        	BeanUtils.copyProperties(product, productResponse);
		        	
		        	return productResponse;
		        })
		        .collect(Collectors.toList());
		
		
		return productsByOrderPrice;
	}

	@Override
	public List<ProductResponse> getProductsByCategory(String category, Pageable pageable) {
		
		Page<Product> productPage = productRepository.findByCategory(category, pageable);
		
		List<ProductResponse> productResponse = productPage.stream()
		           .map(product ->  new ProductResponse(
		        		      product.getId(),
		        			  product.getName(),
		        			  product.getPrice(),
		        			  product.getCategory(),
		        			  product.getStock(),
		        			  product.getAvailable()
		        		))
		           .collect(Collectors.toList());
		
		return productResponse;
	}

	

}
