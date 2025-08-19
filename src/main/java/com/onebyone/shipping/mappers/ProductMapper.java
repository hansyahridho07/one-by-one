package com.onebyone.shipping.mappers;

import com.onebyone.shipping.data.product.request.CreateProductDataRequest;
import com.onebyone.shipping.data.product.request.UpdateProductDataRequest;
import com.onebyone.shipping.data.product.response.GetDetailProductDataResponse;
import com.onebyone.shipping.data.product.response.GetPaginationProductDataResponses;
import com.onebyone.shipping.entities.Product;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(source = "quantity", target = "qty")
    Product toSave(CreateProductDataRequest request);
    
    @Mapping(source = "quantity", target = "qty")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget Product product, UpdateProductDataRequest request);
    
    GetPaginationProductDataResponses toPagination(Product product);
    
    @Mapping(source = "qty", target = "quantity")
    GetDetailProductDataResponse toDetail(Product product);
}
