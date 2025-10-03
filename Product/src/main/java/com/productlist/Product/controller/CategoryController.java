package com.productlist.Product.controller;


import com.productlist.Product.dto.CategoryDTO;
import com.productlist.Product.entity.Category;
import com.productlist.Product.exceptions.CategoryAlreadyExistException;
import com.productlist.Product.service.CategoryService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/categories")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoryService;


    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CategoryDTO categoryDTO){

        // handling the category already exist exception
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(categoryService.createCategory(categoryDTO));

        //return new ResponseEntity<>(categoryService.createCategory(categoryDTO), HttpStatus.CREATED);
    }

    // get all categories
    @GetMapping
    public List<CategoryDTO> getAllCategories(){
        return categoryService.getAllCategories();
    }

    // get category by id
    @GetMapping("/{id}")
    public CategoryDTO getCategoryId(@PathVariable Long id){
        return categoryService.getCategoryById(id);
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    // delete Category by id
    @DeleteMapping("/{id}")
    public String deleteCategoryById(@PathVariable Long id){
        return categoryService.deleteCategory(id);
    }
}
