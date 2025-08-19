package com.onebyone.shipping.data.product.response;

import com.onebyone.shipping.enums.GeneralStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class GetPaginationProductDataResponses {
    private Long productId;
    private String name;
    private Integer price;
    private Integer qty;
    private Integer weight;
    private GeneralStatus status;
}
