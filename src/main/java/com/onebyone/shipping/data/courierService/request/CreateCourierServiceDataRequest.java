package com.onebyone.shipping.data.courierService.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCourierServiceDataRequest {
    @NotBlank
    private String name;
    
    @NotBlank
    private String day;
    
    @NotNull
    @Min(value = 0, message = "Price minimal 0")
    private Integer price;
    
    @NotNull
    private Integer courierId;
}
