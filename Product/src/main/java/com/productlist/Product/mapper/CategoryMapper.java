package com.productlist.Product.mapper;

import com.productlist.Product.dto.CategoryDTO;
import com.productlist.Product.entity.Category;

public class CategoryMapper {

    // DTO to ENTITY
    public static Category toCategoryEntity(CategoryDTO categoryDTO){

        Category category = new Category();
        category.setName(categoryDTO.getName());
        return category;
    }

    // ENTITY to DTO
    public static CategoryDTO toCategoryDTO(Category category){
        return new CategoryDTO(
                category.getId(),
                category.getName(),
                category.getProducts()
                        .stream()
                        .map(ProductMapper::toProductDTO)
                        .toList()
        );
    }
}
