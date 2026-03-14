package com.trunghieu.demo.Mapper;

import com.trunghieu.demo.DTO.Response.ProductResponse;
import com.trunghieu.demo.Entity.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    public ProductResponse toResponse(Product product);

    public List<ProductResponse> toResponseList(List<Product> productList);
}
