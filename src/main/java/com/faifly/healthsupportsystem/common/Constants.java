package com.faifly.healthsupportsystem.common;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Constants {

    public static final String NOT_FOUND_DOCTOR = "Doctor not found by id %s";
    public static final String NOT_FOUND_PATIENT = "Patient not found by id %s";
    public static final String VISIT_CONFLICT_MESSAGE = "Doctor or patient already has a visit at this time";
    public static final String VALIDATION_FAIL = "Validation failed";

    public static final String START_END_REQUIRED = "Start and end dates are required";
    public static final String START_BEFORE_END = "Visit start time must be before end time";

}
