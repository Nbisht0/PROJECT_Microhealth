package com.Healthcare.MicroHealth.Controller;

import com.Healthcare.MicroHealth.Model.PatientDetails;
import com.Healthcare.MicroHealth.Service.PatientDetailsService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient-details")

public class PatientDetailsController {

    private final PatientDetailsService service;

    public PatientDetailsController(PatientDetailsService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<PatientDetails> create(@RequestBody PatientDetails patient) {
        return ResponseEntity.ok(service.save(patient));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientDetails> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<PatientDetails> getAll() {
        return service.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }


}
