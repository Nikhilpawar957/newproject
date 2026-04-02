package com.example.demo.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDto {
	@NotNull(message = "the name can't be null")
	private String name;
	@Min(value = 0, message = "the price can't be less then 0")
	private Double price;
	private Long brandId;
}
