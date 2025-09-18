package com.faifly.healthsupportsystem.controller.validation.validator;

import com.faifly.healthsupportsystem.controller.request.CreateVisitRequest;
import com.faifly.healthsupportsystem.controller.validation.annotation.ValidVisitDate;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

import static com.faifly.healthsupportsystem.common.Constants.*;

@Component
public class ValidVisitDateValidator implements ConstraintValidator<ValidVisitDate, CreateVisitRequest> {

    @Override
    public boolean isValid(CreateVisitRequest value, ConstraintValidatorContext context) {
        context.disableDefaultConstraintViolation();

        if (value.start() == null || value.end() == null) {
            addViolation(context, value.start() == null ? "start" : "end", START_END_REQUIRED);
            return false;
        }

        if (!value.start().isBefore(value.end())) {
            addViolation(context, "start", START_BEFORE_END);
            return false;
        }

        return true;
    }

    private void addViolation(ConstraintValidatorContext context, String field, String message) {
        context.buildConstraintViolationWithTemplate(message)
                .addPropertyNode(field)
                .addConstraintViolation();
    }

}
