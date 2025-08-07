package com.example.demo.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MobileNumberValidator implements ConstraintValidator<ValidMobileNumber, String> {
    @Override
    public boolean isValid(String mobileNumber, ConstraintValidatorContext context) {
        if(mobileNumber == null) return false;

        return mobileNumber.matches("^(98|97)[0-9]{8}$");
    }
}
