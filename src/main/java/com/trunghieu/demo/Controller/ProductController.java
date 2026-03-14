package com.trunghieu.demo.Controller;

import com.trunghieu.demo.DTO.Response.ApiResponse;
import com.trunghieu.demo.DTO.Response.ProductResponse;
import com.trunghieu.demo.Repository.ProductRepository;
import com.trunghieu.demo.Service.ProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@CrossOrigin("*")
@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class ProductController {
    ProductService productService;

    @GetMapping("/api/flash-sale/product")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAll(){
        return ResponseEntity.ok(productService.getAll());
    }
}
