package com.onebyone.shipping.data.shipment.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateShipmentDataRequest {
    @Pattern(regexp = "PENDING|PROCESSING|READY_TO_SHIP|IN_TRANSIT|OUT_OF_DELIVERY|ON_HOLD|DELIVERED|FAILED_ATTEMPT|RETURN_TO_SENDER|CANCELLED",
        message = "Must be PENDING|PROCESSING|READY_TO_SHIP|IN_TRANSIT|OUT_OF_DELIVERY|ON_HOLD|DELIVERED|FAILED_ATTEMPT|RETURN_TO_SENDER|CANCELLED")
    private String status;
    
    @NotNull
    @Positive(message = "shipmentId must positive number")
    private Long shipmentId;
}
