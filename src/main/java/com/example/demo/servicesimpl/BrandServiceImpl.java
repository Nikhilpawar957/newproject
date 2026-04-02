package com.example.demo.servicesimpl;

import java.util.List;

import com.example.demo.dtos.BrandDto;
import com.example.demo.entities.Brand;
import com.example.demo.repositories.BrandRepo;
import com.example.demo.services.BrandService;

public class BrandServiceImpl implements BrandService {
	
	BrandRepo brandRepo;
	
	public BrandServiceImpl(BrandRepo brandRepo) {
		this.brandRepo = brandRepo;
	}
	
	private BrandDto mapToDto(Brand brand) {
		BrandDto resDto = new BrandDto();
		resDto.setId(brand.getId());
		resDto.setName(brand.getName());
		return resDto;
	}

	@Override
	public List<BrandDto> getAllBrands() {
		List<Brand> brands = brandRepo.findAll();
		return brands.stream().map(this::mapToDto).toList();
	}

	@Override
	public BrandDto getBrandById(Long id) {
		Brand brand = brandRepo.findById(id).orElseThrow(()->new RuntimeException("Brand Not Found"));
		return mapToDto(brand);
	}

	@Override
	public BrandDto addBrand(BrandDto brandDto) {
		Brand brand = new Brand();
		brand.setId(brandDto.getId());
		brand.setName(brand.getName());
		Brand savedBrand = brandRepo.save(brand);
		return mapToDto(savedBrand);
	}

	@Override
	public BrandDto updateBrand(Long id, BrandDto brandDto) {
		Brand brand = brandRepo.findById(id).orElseThrow(()->new RuntimeException("Brand Not Found"));
		brand.setId(brandDto.getId());
		brand.setName(brandDto.getName());
		Brand savedBrand = brandRepo.save(brand);
		return mapToDto(savedBrand);
	}

	@Override
	public boolean deleteBrand(Long id) {
		Brand brand = brandRepo.findById(id).orElse(null);
		if(brand != null) {
			brandRepo.delete(brand);
			return true;
		}else {			
			return false;
		}
	}

}
