package com.Healthcare.MicroHealth.Controller;


import com.Healthcare.MicroHealth.Model.PatientSymptom;
import com.Healthcare.MicroHealth.Service.PatientSymptomsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient-symptoms")

public class PatientSymptomsController {


    private final PatientSymptomsService service;

    public PatientSymptomsController(PatientSymptomsService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<PatientSymptom> create(@RequestBody PatientSymptom symptoms) {
        return ResponseEntity.ok(service.save(symptoms));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientSymptom> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<PatientSymptom> getAll() {
        return service.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
