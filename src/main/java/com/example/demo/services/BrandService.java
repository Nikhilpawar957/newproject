package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.BrandDto;

public interface BrandService {
	List<BrandDto> getAllBrands();
	
	BrandDto getBrandById(Long id);

	BrandDto addBrand(BrandDto brandDto);
	
	BrandDto updateBrand(Long id, BrandDto brandDto);
	
	boolean deleteBrand(Long id);
}
