package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.ProductRequestDto;
import com.example.demo.dtos.ProductResponseDto;

public interface ProductService {
	List<ProductResponseDto> getAllProducts();

	List<ProductResponseDto> getProductFilterByPrice(Integer min, Integer max);

	ProductResponseDto getProductById(Long id);

	ProductResponseDto addProduct(ProductRequestDto productDto);

	ProductResponseDto updateProduct(Long id, ProductRequestDto productDto);
	
	boolean deleteProduct(Long id);
}
