package com.onebyone.shipping.data.general;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class PaginationParam {
    private Integer size = 10;
    private Integer page = 1;
    private String q;
}
