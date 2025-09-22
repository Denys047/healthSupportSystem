package com.faifly.healthsupportsystem.controller.response;

import java.util.List;

public record PatientSearchResponse(List<PatientResponse> data, Long count) {

}
