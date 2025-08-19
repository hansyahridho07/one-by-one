package com.onebyone.shipping.mappers;

import com.onebyone.shipping.data.courier.request.CreateCourierDataRequest;
import com.onebyone.shipping.data.courier.request.UpdateCourierDataRequest;
import com.onebyone.shipping.data.courier.response.GetDetailCourierDataResponse;
import com.onebyone.shipping.data.courier.response.GetPaginationCourierDataResponse;
import com.onebyone.shipping.entities.Courier;
import com.onebyone.shipping.entities.CourierService;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CourierMapper {
    
    @Mapping(target = "status", constant = "ACTIVE")
    Courier toSave(CreateCourierDataRequest request);
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUpdate(@MappingTarget Courier courier, UpdateCourierDataRequest request);
    
    GetDetailCourierDataResponse toDetail(Courier courier);
    
    @Mapping(source = "courierServices", target = "services")
    GetPaginationCourierDataResponse toPagination(Courier courier);
    
    @Mapping(source = "courierServiceId", target = "id")
    GetPaginationCourierDataResponse.ServiceCourier toDetailService(CourierService service);
}
