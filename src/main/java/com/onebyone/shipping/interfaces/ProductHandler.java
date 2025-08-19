package com.onebyone.shipping.interfaces;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.product.request.CreateProductDataRequest;
import com.onebyone.shipping.data.product.request.UpdateProductDataRequest;
import com.onebyone.shipping.data.product.response.GetDetailProductDataResponse;
import com.onebyone.shipping.data.product.response.GetPaginationProductDataResponses;
import org.springframework.data.domain.Page;

public interface ProductHandler {
    void createProduct(CreateProductDataRequest request);
    void updateProduct(UpdateProductDataRequest request, Long id);
    void deleteProduct(Long id);
    Page<GetPaginationProductDataResponses> getProducts(PaginationParam request);
    GetDetailProductDataResponse getDetail(Long id);
}
