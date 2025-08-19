package com.onebyone.shipping.data.product.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductDataRequest {
    
    @NotBlank private String name;
    
    @NotNull
    @Min(value = 0, message = "Price minimal 0")
    private Integer price;
    
    @NotNull
    @Min(value = 0, message = "Price minimal 0")
    private Integer quantity;
    
    @NotNull
    @Min(value = 1, message = "Price minimal 1")
    private Integer weight;
}
