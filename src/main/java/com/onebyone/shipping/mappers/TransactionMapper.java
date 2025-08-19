package com.onebyone.shipping.mappers;

import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.data.transaction.request.CreateTransactionDataRequest;
import com.onebyone.shipping.entities.CustomerAddress;
import com.onebyone.shipping.entities.Transaction;
import com.onebyone.shipping.mappers.service.TransactionMapperService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {
    TransactionMapperService.class
})
public interface TransactionMapper {
    
    @Mapping(source = ".", target = "code", qualifiedByName = "setUniqueCode")
    @Mapping(source = "quantity", target = "qty")
    @Mapping(target = "status", constant = "SUCCESS")
    Transaction toSaveTransaction(CreateTransactionDataRequest.RequestTransaction request);
    
    @Mapping(source = "customerName", target = "name")
    @Mapping(source = "customerNik", target = "nik")
    CustomerAddress toSaveCustomerAddress(CreateTransactionDataRequest.RequestCustomerAddress request);
    
    SimpleShipmentDataTable.DetailTransaction toDetailTransaction(Transaction transaction);
}
