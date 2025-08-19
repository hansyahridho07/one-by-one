package com.onebyone.shipping.mappers;

import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.entities.CustomerAddress;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerAddressMapper {
    
    SimpleShipmentDataTable.DetailCustomerAddress toDetailCustomerAddress(CustomerAddress customerAddress);
}
