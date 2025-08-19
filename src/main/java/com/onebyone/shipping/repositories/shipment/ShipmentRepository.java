package com.onebyone.shipping.repositories.shipment;

import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDetailDataResponse;
import com.onebyone.shipping.entities.Shipment;
import com.onebyone.shipping.enums.ShippingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Long>, ShipmentRepositoryExtend {
    @Query("""
        select new com.onebyone.shipping.data.shipment.response.SimpleShipmentDetailDataResponse(s.shipmentId, s.status, t.transactionId)
        from Shipment s
        join Transaction t on t.transactionId = s.transaction.transactionId
        where s.shipmentId = :id
    """)
    Optional<SimpleShipmentDetailDataResponse> findSimpleShipmentDataTable(@Param("id")Long id);
    
    @Modifying
    @Query("update Shipment set status = :status where shipmentId = :id")
    void updateStatus(@Param("id")Long id, @Param("status") ShippingStatus status);
}
