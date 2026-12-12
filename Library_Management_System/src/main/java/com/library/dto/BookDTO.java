package com.library.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {
	
	private int id;
	@NotBlank(message = "Invalid Tittle")
	private String tittle;
	@NotBlank(message = "Invalid Author")
	private String author;
	@NotBlank(message = "Invalid Category")
	private String category;
	@NotBlank(message = "Invalid Language")
    private String language;
	@Min(value = 1)
	@Max(value = 500)
	private int pages;
	@DecimalMin(value = "0.0")
	@DecimalMax(value = "10000.0")
	private double price;

}
