package com.onebyone.shipping.repositories.shipment;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ShipmentRepositoryExtend {
    Page<SimpleShipmentDataTable> findDataTables(PaginationParam param, Pageable pageable);
}
