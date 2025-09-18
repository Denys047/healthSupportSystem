package com.faifly.healthsupportsystem.controller.response;

import java.util.List;

public record PatientResponse(String firstName, String lastName, List<VisitResponse> lastVisits) {

}
