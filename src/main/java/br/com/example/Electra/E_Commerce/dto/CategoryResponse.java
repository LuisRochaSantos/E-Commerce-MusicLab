package br.com.example.Electra.E_Commerce.dto;

import br.com.example.Electra.E_Commerce.model.Category;

public record CategoryResponse(Long id, String name, String description) {
    public static CategoryResponse fromEntity(Category category){

        return new CategoryResponse(category.getId(), category.getName(), category.getDescription());
    }

}