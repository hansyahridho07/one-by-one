package com.onebyone.shipping.services.shipment.query;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.repositories.shipment.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetDataTableShipmentService {
    
    final ShipmentRepository shipmentRepository;
    public Page<SimpleShipmentDataTable> execute(PaginationParam param){
        Pageable pageable = PageRequest.of(param.getPage() - 1, param.getSize());
        return shipmentRepository.findDataTables(param, pageable);
    }
}
