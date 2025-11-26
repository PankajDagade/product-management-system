package com.example.productmanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Product name is required")
	private String name;
	
	@Positive(message = "Price must be greater than 0")
	private double price;
	
	@NotBlank(message = "Category is required")
	private String category;
	
	@PositiveOrZero(message = "Stock must be 0 or greater")
	private int stock;
	
	@NotNull(message = "Availability status must be provided")
	private Boolean available;

}
