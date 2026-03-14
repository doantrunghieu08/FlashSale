package com.trunghieu.demo.Controller;

import com.trunghieu.demo.DTO.Request.OrderCreationRequest;
import com.trunghieu.demo.DTO.Response.ApiResponse;
import com.trunghieu.demo.DTO.Response.OrderResponse;
import com.trunghieu.demo.Service.OrderService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@CrossOrigin("*")
@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class OrderController {
    OrderService orderService;

    @PostMapping("/api/flash-sale/order")
    public ResponseEntity<ApiResponse<OrderResponse>> addOrder(@RequestBody OrderCreationRequest request){
        return ResponseEntity.ok(orderService.placeOrder(request));
    }
}
