package com.trunghieu.demo.Entity;

import com.trunghieu.demo.Enum.OrderStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.aspectj.weaver.ast.Or;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@Table(name = "orders")
public class Order {
    @Id
    int id;

    @ManyToOne(fetch = FetchType.LAZY)
            @JoinColumn(name = "user_id")
    User user;

    @ManyToOne(fetch = FetchType.LAZY)
            @JoinColumn(name = "product_id")
    Product product;

    int quantity;

    @Enumerated(EnumType.STRING)
    OrderStatus status;

}
