package com.Healthcare.MicroHealth.Service;

import com.Healthcare.MicroHealth.Model.PatientDetails;
import com.Healthcare.MicroHealth.Repository.PatientDetailsRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class PatientDetailsService {

    private final PatientDetailsRepository repository;

    public PatientDetailsService(PatientDetailsRepository repository) {
        this.repository = repository;
    }


    public PatientDetails save(PatientDetails patient) {
        return repository.save(patient);
    }

    public Optional<PatientDetails> findById(Long id) {
        return repository.findById(id);
    }

    public List<PatientDetails> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
