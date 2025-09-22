package com.faifly.healthsupportsystem.controller.request;

import java.util.List;

public record SearchVisitRequest(int page, int size, String patientName, List<Integer> doctorIds) {

}
