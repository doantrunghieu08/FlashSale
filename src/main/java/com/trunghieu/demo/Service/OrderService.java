package com.trunghieu.demo.Service;

import com.trunghieu.demo.DTO.Request.OrderCreationRequest;
import com.trunghieu.demo.DTO.Response.ApiResponse;
import com.trunghieu.demo.DTO.Response.OrderResponse;
import com.trunghieu.demo.Entity.Order;
import com.trunghieu.demo.Entity.Product;
import com.trunghieu.demo.Entity.User;
import com.trunghieu.demo.Enum.OrderStatus;
import com.trunghieu.demo.Exception.AppException;
import com.trunghieu.demo.Exception.ErrorCode;
import com.trunghieu.demo.Mapper.OrderMapper;
import com.trunghieu.demo.Repository.OrderRepository;
import com.trunghieu.demo.Repository.ProductRepository;
import com.trunghieu.demo.Repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class OrderService {

    UserRepository userRepository;
    ProductRepository productRepository;
    OrderRepository orderRepository;
    OrderMapper orderMapper;

    @Transactional
    public ApiResponse<OrderResponse> placeOrder(OrderCreationRequest request){

        Product product = productRepository.findByIdWithLock(request.getProductID())
                .orElseThrow(() -> new AppException(ErrorCode.NOT_EXIT_EXCEPTION));

        User user = userRepository.findById(request.getUserID()).orElseThrow(() -> new AppException(ErrorCode.NOT_EXIT_EXCEPTION));



        if (product.getStock() < request.getQuantity()) {
            return new ApiResponse<>(ErrorCode.EXXEEDS_THE_QUANTITY_EXCEPTION.getCode(), ErrorCode.EXXEEDS_THE_QUANTITY_EXCEPTION.getMessagge(), null);
        }


        int totalAlreadyBought = orderRepository.getTotalPurchased(request.getUserID());


        if (totalAlreadyBought + request.getQuantity() > 2) {
            throw new RuntimeException("Vuot qua so luong");
        }


        product.setStock(product.getStock() - request.getQuantity());
        productRepository.save(product);


        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(request.getQuantity());
        order.setStatus(OrderStatus.SUCCESS);
        orderRepository.save(order);
        OrderResponse response = orderMapper.toResponse(order);


        return new ApiResponse<>(200, "Đặt hàng thành công", response);

    }
}
