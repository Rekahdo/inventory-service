package com.rekahdo.inventory_service.validations.validators;

import com.rekahdo.inventory_service.validations.annotations.PhoneNumber;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneNumberValidator implements ConstraintValidator<PhoneNumber, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null) return true;

        if(value.startsWith("0") && value.length() != 11) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Phone number that starts with '0' should contain 11 digits").addConstraintViolation();
            return false;
        }

        if(!value.startsWith("0") && value.length() != 10) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Phone number that does not starts with '0' should contain 10 digits").addConstraintViolation();
            return false;
        }

        if(!value.matches("^[0-9]\\d{9,10}$")) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Phone number should only contain 10 to 11 digits").addConstraintViolation();
            return false;
        }

        return true;
    }

}
