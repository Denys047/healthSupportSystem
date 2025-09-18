package com.faifly.healthsupportsystem.controller.request;

import com.faifly.healthsupportsystem.controller.validation.annotation.ValidVisitDate;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@ValidVisitDate
public record CreateVisitRequest(

        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        LocalDateTime start,

        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        LocalDateTime end,

        @NotNull(message = "Patient ID is required")
        @Min(value = 1, message = "Patient ID must be greater than 0")
        Integer patientId,

        @NotNull(message = "Doctor ID is required")
        @Min(value = 1, message = "Doctor ID must be greater than 0")
        Integer doctorId

) {


}
