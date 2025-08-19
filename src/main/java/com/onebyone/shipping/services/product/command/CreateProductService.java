package com.onebyone.shipping.services.product.command;

import com.onebyone.shipping.data.product.request.CreateProductDataRequest;
import com.onebyone.shipping.mappers.ProductMapper;
import com.onebyone.shipping.repositories.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    
    public void execute(CreateProductDataRequest request){
        productRepository.save(productMapper.toSave(request));
    }
}
