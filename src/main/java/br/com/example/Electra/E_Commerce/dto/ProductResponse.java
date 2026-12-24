package br.com.example.Electra.E_Commerce.dto;

import br.com.example.Electra.E_Commerce.model.Category;
import br.com.example.Electra.E_Commerce.model.Product;

import java.math.BigDecimal;

public record ProductResponse(Long id, String name, String description, BigDecimal price, String brand, Integer stockQuantity
, Category category) {
    public static ProductResponse fromEntity(Product product) {
        return new ProductResponse(product.getId() ,product.getName() ,product.getDescription(),
                product.getPrice(), product.getBrand(), product.getStockQuantity(), product.getCategory());
    }
}
