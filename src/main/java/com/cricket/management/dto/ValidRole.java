package com.cricket.management.dto;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = RoleValidator.class)
public @interface ValidRole {
    String message() default "Invalid role. Allowed values are: BATSMAN, BOWLER, KEEPER";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}