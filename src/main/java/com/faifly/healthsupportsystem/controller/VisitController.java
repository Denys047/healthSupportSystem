package com.faifly.healthsupportsystem.controller;

import com.faifly.healthsupportsystem.controller.request.CreateVisitRequest;
import com.faifly.healthsupportsystem.service.VisitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService service;

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody CreateVisitRequest request) {
        service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
