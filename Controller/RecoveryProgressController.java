package com.Healthcare.MicroHealth.Controller;

import com.Healthcare.MicroHealth.dto.RecoveryProgressRequest;
import com.Healthcare.MicroHealth.Service.UserService;

import com.Healthcare.MicroHealth.Model.RecoveryProgress;
import com.Healthcare.MicroHealth.Service.RecoveryProgressService;
import com.Healthcare.MicroHealth.Model.User;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/recovery-progress")

public class RecoveryProgressController {

    private final RecoveryProgressService service;
    private final UserService userService;

    public RecoveryProgressController(RecoveryProgressService service , UserService userService ) {
        this.service = service;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody RecoveryProgressRequest request) {
        // Find patient and doctor
        Optional<User> patientOpt = userService.getUserById(request.getPatientId());
        Optional<User> doctorOpt = userService.getUserById(request.getDoctorId());

        if (patientOpt.isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Patient with ID " + request.getPatientId() + " not found.");
        }

        if (doctorOpt.isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Doctor with ID " + request.getDoctorId() + " not found.");
        }

        // Map DTO to entity
        RecoveryProgress progress = new RecoveryProgress(
                patientOpt.get(),
                doctorOpt.get(),
                request.getNotes(),
                request.getDate()
        );

        // Save and return
        RecoveryProgress savedProgress = service.save(progress);
        return ResponseEntity.ok(savedProgress);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<RecoveryProgress>> getByPatientId(@PathVariable Long patientId) {
        List<RecoveryProgress> progressList = service.findByPatientId(patientId);
        if (progressList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(progressList);
    }


    @GetMapping("/{id}")
    public ResponseEntity<RecoveryProgress> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<RecoveryProgress> getAll() {
        return service.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecoveryProgress> updateProgress(
            @PathVariable Long id,
            @RequestBody RecoveryProgressRequest request) {

        return service.findById(id)
                .map(existing -> {
                    // Only update fields you want to change
                    existing.setNotes(request.getNotes());
                    existing.setDate(request.getDate());

                    RecoveryProgress updated = service.save(existing);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }




}
