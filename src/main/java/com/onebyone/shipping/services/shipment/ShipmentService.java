package com.onebyone.shipping.services.shipment;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.shipment.request.UpdateShipmentDataRequest;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.interfaces.ShipmentHandler;
import com.onebyone.shipping.services.shipment.command.UpdateShipmentService;
import com.onebyone.shipping.services.shipment.query.GetDataTableShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShipmentService implements ShipmentHandler {
    final UpdateShipmentService updateShipmentService;
    @Override
    public void updateShipment(UpdateShipmentDataRequest request) {
        updateShipmentService.execute(request);
    }
    
    final GetDataTableShipmentService getDataTableShipmentService;
    @Override
    public Page<SimpleShipmentDataTable> findDataTables(PaginationParam param) {
        return getDataTableShipmentService.execute(param);
    }
}
