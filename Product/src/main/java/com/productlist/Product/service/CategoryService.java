package com.productlist.Product.service;


import com.productlist.Product.dto.CategoryDTO;
import com.productlist.Product.entity.Category;
import com.productlist.Product.mapper.CategoryMapper;
import com.productlist.Product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class CategoryService {


    private CategoryRepository categoryRepository;

    // CREATE CATEGORY
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category = CategoryMapper.toCategoryEntity(categoryDTO);
        category = categoryRepository.save(category);
        return CategoryMapper.toCategoryDTO(category);
    }
}
