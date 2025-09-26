package com.productlist.Product.service;


import com.productlist.Product.dto.CategoryDTO;
import com.productlist.Product.entity.Category;
import com.productlist.Product.mapper.CategoryMapper;
import com.productlist.Product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class CategoryService {


    private CategoryRepository categoryRepository;

    // create category
    public CategoryDTO createCategory(CategoryDTO categoryDTO){

        return CategoryMapper
                .toCategoryDTO(categoryRepository
                        .save(CategoryMapper
                                .toCategoryEntity(categoryDTO)));
    }


    // get all categories
    public List<CategoryDTO> getAllCategories(){
        return categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDTO).toList();
    }


    // get category by id
    public CategoryDTO getCategoryById(Long id){
        return CategoryMapper.toCategoryDTO(categoryRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("No Category Found")));
    }

    // delete category by id
    public String deleteCategory(Long id){
        categoryRepository.deleteById(id);
        return "Category Deleted Successfully!";
    }



}
