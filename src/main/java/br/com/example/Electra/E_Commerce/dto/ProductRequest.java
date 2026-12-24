package br.com.example.Electra.E_Commerce.dto;

import br.com.example.Electra.E_Commerce.model.Category;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductRequest (
        @NotBlank(message = "This field cannot be empty")
        String name,

        @Size(max = 100)
        String description,

        @NotNull(message = "This field cannot be empty")
        BigDecimal price,

        @NotBlank(message = "This field cannot be empty")
        String brand,

        @NotNull(message = "This field cannot be empty")
        @Min(value = 0, message = "Stock cannot be negative")
        Integer stockQuantity,

        @NotNull(message = "This field cannot be empty")
        Long categoryId
){
}
