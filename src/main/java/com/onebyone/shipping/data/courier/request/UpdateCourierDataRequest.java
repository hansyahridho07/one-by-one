package com.onebyone.shipping.data.courier.request;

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
public class UpdateCourierDataRequest extends CreateCourierDataRequest {
    @NotBlank
    @Pattern(regexp = "ACTIVE|DEACTIVE", message = "Must be ACTIVE | DEACTIVE")
    private String status;
}
