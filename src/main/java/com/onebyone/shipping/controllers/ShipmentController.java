package com.onebyone.shipping.controllers;

import com.onebyone.shipping.config.appHandler.responseHandler.ResponseHandler;
import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.shipment.request.UpdateShipmentDataRequest;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.services.shipment.ShipmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/shipment")
public class ShipmentController {
    final ShipmentService shipmentService;
    
    @PatchMapping
    public ResponseEntity<Object> updateShipment(@RequestBody @Valid UpdateShipmentDataRequest request){
        shipmentService.updateShipment(request);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully update shipment status", null);
    }
    
    @GetMapping
    public ResponseEntity<Page<SimpleShipmentDataTable>> getShipmentsDataTable(PaginationParam request){
        Page<SimpleShipmentDataTable> shipmentDataTables = shipmentService.findDataTables(request);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully get shipmentDataTables", shipmentDataTables);
    }
}
