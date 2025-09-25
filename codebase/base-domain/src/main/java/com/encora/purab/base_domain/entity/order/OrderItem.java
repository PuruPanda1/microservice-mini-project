package com.encora.purab.base_domain.entity.order;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long orderItemId;
    Long orderId;
    Long productId;
    int productQuantity;
    double productMRP;
    double discount;
    double finalAmount;

    public OrderItem(Long productId, int productQuantity, double productMRP, double discount) {
        this.productId = productId;
        this.productMRP = productMRP;
        this.discount = discount;
        this.finalAmount = productQuantity * (productMRP - discount);
    }
}
