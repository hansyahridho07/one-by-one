package com.onebyone.shipping.data.shipment.response;

import com.onebyone.shipping.enums.ShippingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SimpleShipmentDetailDataResponse {
    private Long shipmentId;
    private ShippingStatus status;
    private Long transactionId;
}
