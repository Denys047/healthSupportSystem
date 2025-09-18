package com.faifly.healthsupportsystem.controller.response;

import java.time.LocalDateTime;

public record VisitResponse(LocalDateTime start, LocalDateTime end, DoctorResponse doctor) {

}
