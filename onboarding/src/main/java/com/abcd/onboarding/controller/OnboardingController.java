package com.abcd.onboarding.controller;


import com.abcd.onboarding.service.OnboardingService;
import com.student.api.EmployeesApi;
import com.student.model.OnboardingDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class OnboardingController implements EmployeesApi {
    private final OnboardingService service;

    @Override
    public ResponseEntity<OnboardingDTO> add(OnboardingDTO onboardingDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(onboardingDTO));
    }

    @Override
    public ResponseEntity<List<OnboardingDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
