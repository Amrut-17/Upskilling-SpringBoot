package com.productlist.Product.mapper;

import com.productlist.Product.dto.ProductDTO;
import com.productlist.Product.entity.Category;
import com.productlist.Product.entity.Product;

public class ProductMapper {

    // DTO to Entity
    public static Product toProductEntity(ProductDTO productDTO, Category category){

        Product product = new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);

        return product;
    }

    // ENTITY to DTO
    public static ProductDTO toProductDTO(Product product){
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()
        );
    }
}
