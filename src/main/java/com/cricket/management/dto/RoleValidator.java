package com.cricket.management.dto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.List;

public class RoleValidator implements ConstraintValidator<ValidRole, String> {
    
    private final List<String> allowedRoles = Arrays.asList("BATSMAN", "BOWLER", "KEEPER");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        // Converts input text to uppercase to ignore case mismatches automatically
        return allowedRoles.contains(value.toUpperCase().trim());
    }
}