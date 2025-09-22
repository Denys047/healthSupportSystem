package com.faifly.healthsupportsystem.controller;

import com.faifly.healthsupportsystem.controller.request.CreateVisitRequest;
import com.faifly.healthsupportsystem.controller.request.SearchVisitRequest;
import com.faifly.healthsupportsystem.controller.response.PatientSearchResponse;
import com.faifly.healthsupportsystem.service.VisitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService service;

    @GetMapping("/search")
    public ResponseEntity<PatientSearchResponse> findByFilter(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) List<Integer> doctorIds
    ) {
        return ResponseEntity.ok(service.findByFilter(new SearchVisitRequest(page, size, search, doctorIds)));
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody CreateVisitRequest request) {
        service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
