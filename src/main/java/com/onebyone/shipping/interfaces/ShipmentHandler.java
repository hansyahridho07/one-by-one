package com.onebyone.shipping.interfaces;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.shipment.request.UpdateShipmentDataRequest;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import org.springframework.data.domain.Page;

public interface ShipmentHandler {
    void updateShipment(UpdateShipmentDataRequest request);
    Page<SimpleShipmentDataTable> findDataTables(PaginationParam param);
}
