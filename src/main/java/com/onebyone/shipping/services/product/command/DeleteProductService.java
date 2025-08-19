package com.onebyone.shipping.services.product.command;

import com.onebyone.shipping.entities.Product;
import com.onebyone.shipping.repositories.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class DeleteProductService {
    final ProductRepository productRepository;
    
    public void execute(Long id){
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Product not found"));
        productRepository.delete(product);
    }
}
