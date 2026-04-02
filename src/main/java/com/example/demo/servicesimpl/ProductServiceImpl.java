package com.example.demo.servicesimpl;

import java.util.List;

import com.example.demo.dtos.ProductRequestDto;
import com.example.demo.dtos.ProductResponseDto;
import com.example.demo.entities.Brand;
import com.example.demo.entities.Product;
import com.example.demo.repositories.BrandRepo;
import com.example.demo.repositories.ProductRepo;
import com.example.demo.services.ProductService;

public class ProductServiceImpl implements ProductService {

	ProductRepo productRepo;
	BrandRepo brandRepo;

	public ProductServiceImpl(ProductRepo productRepo, BrandRepo brandRepo) {
		this.productRepo = productRepo;
		this.brandRepo = brandRepo;
	}

	private ProductResponseDto mapToDto(Product product) {
		ProductResponseDto resDto = new ProductResponseDto();
		resDto.setId(product.getId());
		resDto.setName(product.getName());
		resDto.setPrice(product.getPrice());
		return resDto;
	}

	@Override
	public List<ProductResponseDto> getAllProducts() {
		List<Product> products = productRepo.findAll();
		return products.stream().map(this::mapToDto).toList();
	}

	@Override
	public List<ProductResponseDto> getProductFilterByPrice(Integer min, Integer max) {
		List<Product> products = productRepo.findByPriceBetween(min, max);
		return products.stream().map(this::mapToDto).toList();
	}

	@Override
	public ProductResponseDto getProductById(Long id) {
		Product product = productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
		return mapToDto(product);
	}

	@Override
	public ProductResponseDto addProduct(ProductRequestDto productDto) {
		Product newProduct = new Product();
		newProduct.setName(productDto.getName());
		newProduct.setPrice(productDto.getPrice());
		Brand brand = brandRepo.findById(productDto.getBrandId()).orElseThrow(() -> new RuntimeException("Brand not found"));		
		newProduct.setBrand(brand);		
		Product savedProduct = productRepo.save(newProduct);
		return mapToDto(savedProduct);
	}

	@Override
	public ProductResponseDto updateProduct(Long id, ProductRequestDto productDto) {
		Product product = productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		
		Brand brand = brandRepo.findById(productDto.getBrandId()).orElseThrow(() -> new RuntimeException("Brand not found"));
		product.setBrand(brand);
		Product savedProduct = productRepo.save(product);
		return mapToDto(savedProduct);
	}

	@Override
	public boolean deleteProduct(Long id) {
		Product product = productRepo.findById(id).orElse(null);
		if (product != null) {
			productRepo.delete(product);
			return true;
		} else {
			return false;
		}
	}

}
