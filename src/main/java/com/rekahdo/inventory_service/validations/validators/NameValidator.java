package com.rekahdo.inventory_service.validations.validators;

import com.rekahdo.inventory_service.validations.annotations.Name;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NameValidator implements ConstraintValidator<Name, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null) return true;

        if(value.length() < 2) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("A valid name should be 2 or more alphabets").addConstraintViolation();
            return false;
        }

        if(value.length() > 15) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("A valid name should be 15 or less alphabets").addConstraintViolation();
            return false;
        }

        if(!value.matches("^[A-Za-z]{2,15}$")) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("name can only contain alphabets").addConstraintViolation();
            return false;
        }

        return true;
    }

}
