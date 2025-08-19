package com.onebyone.shipping.services.product.command;

import com.onebyone.shipping.data.product.request.UpdateProductDataRequest;
import com.onebyone.shipping.entities.Product;
import com.onebyone.shipping.mappers.ProductMapper;
import com.onebyone.shipping.repositories.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class UpdateProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    
    public void execute(UpdateProductDataRequest request, Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Product not found"));
        productMapper.toUpdate(product, request);
        productRepository.save(product);
    }
}
