package com.example.productmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {
	
	private Long id;
	private String name;
	private double price;
	private String category;
	private int stock;
	private Boolean available;

}
