package com.onebyone.shipping.services.product.query;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.product.response.GetPaginationProductDataResponses;
import com.onebyone.shipping.mappers.ProductMapper;
import com.onebyone.shipping.repositories.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetPaginationProductService {
    final ProductRepository productRepository;
    final ProductMapper productMapper;
    
    public Page<GetPaginationProductDataResponses> execute(PaginationParam param){
        Pageable pageable = PageRequest.of(param.getPage() - 1, param.getSize());
        return productRepository.findDataTables(param, pageable)
            .map(productMapper::toPagination);
    }
}
