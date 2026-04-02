package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Brand;

public interface BrandRepo extends JpaRepository<Brand, Long>{

}
