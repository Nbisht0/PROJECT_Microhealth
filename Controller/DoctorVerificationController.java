package com.Healthcare.MicroHealth.Controller;


import com.Healthcare.MicroHealth.Model.DoctorVerification;
import com.Healthcare.MicroHealth.Service.DoctorVerificationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor-verification")

public class DoctorVerificationController {


    private final DoctorVerificationService service;

    public DoctorVerificationController(DoctorVerificationService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<DoctorVerification> create(@RequestBody DoctorVerification doctor) {
        return ResponseEntity.ok(service.save(doctor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorVerification> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<DoctorVerification> getAll() {
        return service.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }



}
