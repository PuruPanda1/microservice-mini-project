package com.encora.purab.product_service.service;

import com.encora.purab.base_domain.entity.product.Product;
import com.encora.purab.base_domain.entity.product.ProductAvailabilityResponse;
import com.encora.purab.product_service.repository.ProductRepository;
import org.apache.coyote.Response;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    ProductRepository productRepository;
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public ResponseEntity<List<Product>> getAllProducts(){
        return ResponseEntity.ok(productRepository.findAll());
    }

    public ResponseEntity<Product> getProductById(Long productId){
        return ResponseEntity.ok(productRepository.findById(productId).orElseThrow());
    }

    public ResponseEntity<Product> createProduct(Product product){
        productRepository.save(product);
        return ResponseEntity.ok(product);
    }

    public ResponseEntity<Product> updateProduct(Product product){
        productRepository.save(product);
        return ResponseEntity.ok(product);
    }

    public ResponseEntity<ProductAvailabilityResponse> getProductAvailability(Long id, int requiredQuantity) {
        Optional<Product> productOptional = productRepository.findById(id);
        if(productOptional.isPresent()){
            Product product = productOptional.get();
            ProductAvailabilityResponse productAvailabilityResponse = new ProductAvailabilityResponse(
                    id,
                    product.getProductQuantity(),
                    product.getProductQuantity() >= requiredQuantity ? true : false
            );
            return ResponseEntity.ok(productAvailabilityResponse);
        }else{
            throw new ResourceNotFoundException("Product with id - " + id + " not found");
        }
    }
}
