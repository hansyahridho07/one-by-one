package com.onebyone.shipping.mappers;

import com.onebyone.shipping.data.courierService.request.CreateCourierServiceDataRequest;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.entities.CourierService;
import com.onebyone.shipping.mappers.service.CourierServiceMapperService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {
    CourierServiceMapperService.class
})
public interface CourierServiceMapper {
    
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(source = "courierId", target = "courier", qualifiedByName = "setCourier")
    CourierService toSave(CreateCourierServiceDataRequest request);
    
    SimpleShipmentDataTable.DetailCourierService toDetailCourierService(CourierService courierService);
}
