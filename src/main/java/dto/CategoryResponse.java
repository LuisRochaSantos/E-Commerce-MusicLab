package dto;

import model.Category;

public record CategoryResponse(Long id, String name, String description) {
    public static CategoryResponse fromEntity(Category category){
        return new CategoryResponse(null, null, null);
    }

}