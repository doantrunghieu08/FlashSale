package com.trunghieu.demo.Service;

import com.trunghieu.demo.DTO.Response.ApiResponse;
import com.trunghieu.demo.DTO.Response.ProductResponse;
import com.trunghieu.demo.Entity.Product;
import com.trunghieu.demo.Mapper.ProductMapper;
import com.trunghieu.demo.Repository.ProductRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class ProductService {
    ProductRepository productRepository;
    ProductMapper productMapper;

    public ApiResponse<List<ProductResponse>> getAll(){
        List<Product> productList = productRepository.findAll();
        if(CollectionUtils.isEmpty(productList)){
            return new ApiResponse<>(203, "Không có sản phẩm nào", null);
        }
        return new ApiResponse<>(200, "Lấy danh sách sản phẩm thành công", productMapper.toResponseList(productList));
    }

}
