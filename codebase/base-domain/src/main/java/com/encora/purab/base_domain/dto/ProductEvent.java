package com.encora.purab.base_domain.dto;

import com.encora.purab.base_domain.entity.product.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductEvent {
    Product product;
    String status;
    String message;
}
