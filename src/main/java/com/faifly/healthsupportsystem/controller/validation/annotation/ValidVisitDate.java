package com.faifly.healthsupportsystem.controller.validation.annotation;

import com.faifly.healthsupportsystem.controller.validation.validator.ValidVisitDateValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidVisitDateValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidVisitDate {

    String message() default "Invalid visit dates";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
