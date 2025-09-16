package com.Healthcare.MicroHealth.Service;

import com.Healthcare.MicroHealth.Model.RecoveryProgress;
import com.Healthcare.MicroHealth.Repository.RecoveryProgressRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class RecoveryProgressService {

    private final RecoveryProgressRepository repository;

    public RecoveryProgressService(RecoveryProgressRepository repository) {
        this.repository = repository;
    }


    public RecoveryProgress save(RecoveryProgress progress) {
        return repository.save(progress);
    }

    public Optional<RecoveryProgress> findById(Long id) {
        return repository.findById(id);
    }

    public List<RecoveryProgress> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }


    public List<RecoveryProgress> findByPatientId(Long patientId) {
        return repository.findByPatientId(patientId);
    }
}
