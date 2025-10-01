package com.productlist.Product.service;


import com.productlist.Product.dto.CategoryDTO;
import com.productlist.Product.entity.Category;
import com.productlist.Product.exceptions.CategoryAlreadyExistException;
import com.productlist.Product.mapper.CategoryMapper;
import com.productlist.Product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@AllArgsConstructor
public class CategoryService {


    private CategoryRepository categoryRepository;

    // create category
    public CategoryDTO createCategory(CategoryDTO categoryDTO){

        // to check if the category is already present or not..
        Optional<Category> optionalCategory = categoryRepository.findByName(categoryDTO.getName());
        if(optionalCategory.isPresent()){
            throw new CategoryAlreadyExistException("Category Name "+ categoryDTO.getName() +" already present...");
        }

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
