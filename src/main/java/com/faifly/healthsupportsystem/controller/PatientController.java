package com.faifly.healthsupportsystem.controller;

import com.faifly.healthsupportsystem.controller.response.PatientSearchResponse;
import com.faifly.healthsupportsystem.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    @GetMapping
    public ResponseEntity<PatientSearchResponse> findByFilter(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) List<Integer> doctorIds
    ) {
        return ResponseEntity.ok(service.search(PageRequest.of(page, size), search, doctorIds));
    }

}
