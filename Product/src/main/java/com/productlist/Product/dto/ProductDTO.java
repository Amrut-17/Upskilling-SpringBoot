package com.productlist.Product.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    public Long id;
    public String name;
    public String description;
    public Double price;
    public Long categoryId;
}
