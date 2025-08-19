package com.onebyone.shipping.services.product.query;

import com.onebyone.shipping.data.product.response.GetDetailProductDataResponse;
import com.onebyone.shipping.mappers.ProductMapper;
import com.onebyone.shipping.repositories.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class GetDetailProductService {
    final ProductRepository productRepository;
    final ProductMapper productMapper;
    
    public GetDetailProductDataResponse execute(Long id){
        return productRepository.findById(id)
            .map(productMapper::toDetail)
            .orElseThrow(() -> new NoSuchElementException("Product not found"));
    }
}
