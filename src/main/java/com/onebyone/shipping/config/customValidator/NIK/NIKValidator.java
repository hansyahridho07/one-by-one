package com.onebyone.shipping.config.customValidator.NIK;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NIKValidator implements ConstraintValidator<NIK, String> {
    private Boolean required;
    
    @Override
    public void initialize(NIK constraintAnnotation) {
        this.required = constraintAnnotation.required();
    }
    
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // kalau null atau kosong
        if (value == null || value.isBlank()) {
            return !required; // kalau required=false, boleh kosong
        }
        // cek panjang = 16 dan semua digit
        return value.length() == 16 && value.chars().allMatch(Character::isDigit);
    }
}
