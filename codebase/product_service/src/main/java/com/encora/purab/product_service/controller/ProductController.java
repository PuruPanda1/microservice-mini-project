package com.encora.purab.product_service.controller;

import com.encora.purab.base_domain.entity.product.Product;
import com.encora.purab.base_domain.entity.product.ProductAvailabilityResponse;
import com.encora.purab.product_service.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    ProductService productService;
    public ProductController(ProductService productService){
        this.productService = productService;
    }
    @GetMapping("")
    ResponseEntity<List<Product>> getAllProducts(){
        return productService.getAllProducts();
    }

    @PostMapping("")
    ResponseEntity<Product> createProduct(@RequestBody Product product){
        return productService.createProduct(product);
    }

    @GetMapping("/{id}")
    ResponseEntity<Product> getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @GetMapping("/{id}/availability")
    ResponseEntity<ProductAvailabilityResponse> getProductAvailability(
            @PathVariable Long id,
            @RequestParam("quantity") int requiredQuantity
    ){
        return productService.getProductAvailability(id, requiredQuantity);
    }

}
