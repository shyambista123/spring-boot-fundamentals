package com.example.demo.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented //Makes this annotation show up in javadoc. Optional
@Constraint(validatedBy = MobileNumberValidator.class) //Tells Spring that the logic to validate this annotation is in the MobileNumberValidator class.
@Target({ElementType.FIELD, ElementType.PARAMETER}) // Specifies where the annotation can be used, in this case on fields or method parameters
@Retention(RetentionPolicy.RUNTIME) // Keeps the annotation available at runtime so Spring can read it during execution.
public @interface ValidMobileNumber {
    String message() default "Invalid mobile number";
    Class<?>[] groups() default {}; //used for grouping validations
    Class<? extends Payload>[] payload() default {}; // carries metadata info
}
