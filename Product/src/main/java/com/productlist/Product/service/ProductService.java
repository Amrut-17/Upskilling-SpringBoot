package com.productlist.Product.service;


import com.productlist.Product.dto.ProductDTO;
import com.productlist.Product.entity.Category;
import com.productlist.Product.entity.Product;
import com.productlist.Product.exceptions.CategoryNotFoundException;
import com.productlist.Product.mapper.ProductMapper;
import com.productlist.Product.repository.CategoryRepository;
import com.productlist.Product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    // to create new product and save into repo.
    public ProductDTO createProduct(ProductDTO productDTO){

        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category id not found"));

        Product product = ProductMapper.toProductEntity(productDTO, category);
        product = productRepository.save(product);

        return ProductMapper.toProductDTO(product);
    }

    //get all products
    public List<ProductDTO> getAllProducts(){
        return productRepository.findAll().stream().map(ProductMapper::toProductDTO).toList();
    }

    //get product by id
    public ProductDTO getProductById(Long id){
        return ProductMapper
                .toProductDTO(productRepository
                        .findById(id)
                        .orElseThrow(()-> new RuntimeException("Product id not found!"))
                );
    }


    // delete product by id
    public String deleteProductById(Long id){
        productRepository.deleteById(id);
        return "Product has been deleted!";
    }

    //update product via Id or the payload
    public ProductDTO updateProduct(Long id, ProductDTO productDTO){
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product id not found!"));

        Category category = categoryRepository
                .findById(productDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found!"));


//        return ProductMapper.toProductDTO(productRepository // this is not working....
//                .save(ProductMapper
//                        .toProductEntity(productDTO, category)));

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);
        product = productRepository.save(product);
        return ProductMapper.toProductDTO(product);
    }
}
