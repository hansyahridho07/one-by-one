package com.onebyone.shipping.services.product;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.product.request.CreateProductDataRequest;
import com.onebyone.shipping.data.product.request.UpdateProductDataRequest;
import com.onebyone.shipping.data.product.response.GetDetailProductDataResponse;
import com.onebyone.shipping.data.product.response.GetPaginationProductDataResponses;
import com.onebyone.shipping.interfaces.ProductHandler;
import com.onebyone.shipping.services.product.command.CreateProductService;
import com.onebyone.shipping.services.product.command.DeleteProductService;
import com.onebyone.shipping.services.product.command.UpdateProductService;
import com.onebyone.shipping.services.product.query.GetDetailProductService;
import com.onebyone.shipping.services.product.query.GetPaginationProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService implements ProductHandler {
    final CreateProductService createProductService;
    @Override
    public void createProduct(CreateProductDataRequest request) {
        createProductService.execute(request);
    }
    
    final UpdateProductService updateProductService;
    @Override
    public void updateProduct(UpdateProductDataRequest request, Long id) {
        updateProductService.execute(request, id);
    }
    
    final DeleteProductService deleteProductService;
    @Override
    public void deleteProduct(Long id) {
        deleteProductService.execute(id);
    }
    
    final GetPaginationProductService getPaginationProductService;
    @Override
    public Page<GetPaginationProductDataResponses> getProducts(PaginationParam request) {
        return getPaginationProductService.execute(request);
    }
    
    final GetDetailProductService getDetailProductService;
    @Override
    public GetDetailProductDataResponse getDetail(Long id) {
        return getDetailProductService.execute(id);
    }
}
