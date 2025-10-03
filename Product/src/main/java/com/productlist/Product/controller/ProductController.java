package com.productlist.Product.controller;


import com.productlist.Product.dto.ProductDTO;
import com.productlist.Product.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

    private ProductService productService;

    //create product
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody ProductDTO productDTO){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productService.createProduct(productDTO));

//        return new ResponseEntity<>(productService.createProduct(productDTO), HttpStatus.CREATED);
    }

    //get list of all products
    @GetMapping
    public List<ProductDTO> getAllProducts(){
        return productService.getAllProducts();
    }

    //get product by id
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }


    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    // delete the product
    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable Long id){
        return productService.deleteProductById(id);
    }


    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    //update product
    @PutMapping("/{id}")
    public ProductDTO updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO){
        return productService.updateProduct(id, productDTO);
    }

}