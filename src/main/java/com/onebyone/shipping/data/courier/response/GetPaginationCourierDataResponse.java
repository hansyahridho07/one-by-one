package com.onebyone.shipping.data.courier.response;

import com.onebyone.shipping.enums.GeneralStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class GetPaginationCourierDataResponse {
    private Long courierId;
    private String name;
    private GeneralStatus status;
    private List<ServiceCourier> services;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @SuperBuilder
    public static class ServiceCourier {
        private Long id;
        private String name;
        private String day;
        private Integer price;
    }
}
