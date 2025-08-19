package com.onebyone.shipping.data.product.request;

import com.onebyone.shipping.enums.GeneralStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class UpdateProductDataRequest extends CreateProductDataRequest {
    @NotBlank
    @Pattern(regexp = "ACTIVE|DEACTIVE", message = "Must be ACTIVE | DEACTIVE")
    private String status;
}
