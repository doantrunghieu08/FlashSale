package com.trunghieu.demo.Mapper;

import com.trunghieu.demo.DTO.Response.OrderResponse;
import com.trunghieu.demo.Entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(target = "username", source = "user.username")
    @Mapping(target = "productName", source = "product.name")
    public OrderResponse toResponse(Order order);
}
