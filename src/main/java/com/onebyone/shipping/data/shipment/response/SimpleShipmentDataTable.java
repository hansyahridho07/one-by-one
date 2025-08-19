package com.onebyone.shipping.data.shipment.response;

import com.onebyone.shipping.enums.ShippingStatus;
import com.onebyone.shipping.enums.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class SimpleShipmentDataTable {
    private Long shipmentId;
    private ShippingStatus status;
    private Integer shippingCost;
    private String trackingNumber;
    private DetailTransaction transaction;
    private DetailCustomerAddress customerAddress;
    private DetailCourierService courierService;
    
    @Data
    @AllArgsConstructor
    @Builder
    @NoArgsConstructor
    public static class DetailTransaction {
        private Long transactionId;
        private String code;
        private Integer qty;
        private Integer price;
        private Integer totalPrice;
        private Integer weightUnit;
        private Integer weightTotal;
        private TransactionStatus status;
        private ProductDetail product;
        
        @Data
        @AllArgsConstructor
        @Builder
        @NoArgsConstructor
        public static class ProductDetail {
            private Long productId;
            private String name;
        }
    }
    
    @Data
    @AllArgsConstructor
    @Builder
    @NoArgsConstructor
    public static class DetailCustomerAddress {
        private Long customerAddressId;
        private String name;
        private String nik;
        private String fullAddress;
        private String city;
        private String province;
        private String postalCode;
    }
    
    @Data
    @AllArgsConstructor
    @Builder
    @NoArgsConstructor
    public static class DetailCourierService {
        private Long courierServiceId;
        private String name;
        private String day;
        private Integer price;
        private DetailCourier courier;
        
        @Data
        @AllArgsConstructor
        @Builder
        @NoArgsConstructor
        public static class DetailCourier {
            private Long courierId;
            private String name;
        }
    }
}
