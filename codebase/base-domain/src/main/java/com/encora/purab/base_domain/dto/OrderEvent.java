package com.encora.purab.base_domain.dto;

import com.encora.purab.base_domain.entity.order.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    Order order;
    String status;
    String message;
}
