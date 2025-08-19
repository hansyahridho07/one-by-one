package com.onebyone.shipping.services.shipment.command;

import com.onebyone.shipping.data.shipment.request.UpdateShipmentDataRequest;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDetailDataResponse;
import com.onebyone.shipping.enums.ShippingStatus;
import com.onebyone.shipping.enums.TransactionStatus;
import com.onebyone.shipping.repositories.shipment.ShipmentRepository;
import com.onebyone.shipping.repositories.transaction.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class UpdateShipmentService {
    final ShipmentRepository shipmentRepository;
    final TransactionRepository transactionRepository;
    
    private static final List<ShippingStatus> NEGATIVE_LIST = List.of(
        ShippingStatus.CANCELLED, ShippingStatus.RETURN_TO_SENDER
    );
    
    private static final List<ShippingStatus> FINAL_LIST = List.of(
        ShippingStatus.CANCELLED, ShippingStatus.RETURN_TO_SENDER, ShippingStatus.DELIVERED
    );
    
    @Transactional(rollbackFor = Exception.class)
    public void execute(UpdateShipmentDataRequest request){
        ShippingStatus status = ShippingStatus.valueOf(request.getStatus());
        
        SimpleShipmentDetailDataResponse shipment = shipmentRepository.findSimpleShipmentDataTable(request.getShipmentId())
            .orElseThrow(() -> new NoSuchElementException("Shipment not found"));
        
        if(FINAL_LIST.contains(shipment.getStatus())) return;
        
        // jika gagal, ubah status transaction juga
        if(NEGATIVE_LIST.contains(status)){
            TransactionStatus trxStatus = status == ShippingStatus.CANCELLED ? TransactionStatus.REFUND : TransactionStatus.FAILED;
            transactionRepository.updateStatusTransaction(trxStatus, shipment.getTransactionId());
        }
        
        shipmentRepository.updateStatus(request.getShipmentId(), status);
    }
}
