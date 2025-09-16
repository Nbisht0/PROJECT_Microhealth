package com.Healthcare.MicroHealth.Service;

import com.Healthcare.MicroHealth.Model.Prescription;
import com.Healthcare.MicroHealth.Repository.PrescriptionRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class PrescriptionService {

    private final PrescriptionRepository repository;

    public PrescriptionService(PrescriptionRepository repository) {
        this.repository = repository;
    }


    public Prescription save(Prescription prescription) {
        return repository.save(prescription);
    }

    public Optional<Prescription> findById(Long id) {
        return repository.findById(id);
    }

    public List<Prescription> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
