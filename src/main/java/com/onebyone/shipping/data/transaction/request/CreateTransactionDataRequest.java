package com.onebyone.shipping.data.transaction.request;

import com.onebyone.shipping.config.customValidator.NIK.NIK;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTransactionDataRequest {
    @Valid
    @NotNull
    private RequestTransaction transaction;
    
    @Valid
    @NotNull
    private RequestCustomerAddress customer;
    
    @Valid
    @NotNull
    private RequestShipment shipment;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RequestTransaction {
        @NotNull
        @Min(value = 0, message = "Quantity minimal 0")
        private Integer quantity;
        
        @NotNull
        @Positive(message = "ProductId must positive number")
        private Long productId;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RequestCustomerAddress {
        @NotBlank
        private String customerName;
        
        @NIK(required = false)
        private String customerNik;
        
        @NotBlank
        private String fullAddress;
        
        @NotBlank
        private String city;
        
        @NotBlank
        private String province;
        
        private String postalCode;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RequestShipment {
        @NotNull
        @Positive(message = "CourierServiceId must positive number")
        private Long courierServiceId;
    }
}
