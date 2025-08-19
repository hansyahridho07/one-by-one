package com.onebyone.shipping.data.product.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class GetDetailProductDataResponse extends GetPaginationProductDataResponses{
    private Integer weight;
    private Integer quantity;
}
