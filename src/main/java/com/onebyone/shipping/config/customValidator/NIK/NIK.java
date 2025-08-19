package com.onebyone.shipping.config.customValidator.NIK;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = NIKValidator.class)  // validator class
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface NIK {
    String message() default "NIK must 16 digit";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    
    boolean required() default true; // parameter tambahan
}
