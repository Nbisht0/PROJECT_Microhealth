package com.Healthcare.MicroHealth.Service;

import com.Healthcare.MicroHealth.Model.PatientSymptom;
import com.Healthcare.MicroHealth.Repository.PatientSymptomRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientSymptomsService {

    private final PatientSymptomRepository repository;

    public PatientSymptomsService(PatientSymptomRepository repository) {
        this.repository = repository;
    }


    public PatientSymptom save(PatientSymptom symptoms) {
        return repository.save(symptoms);
    }

    public Optional<PatientSymptom> findById(Long id) {
        return repository.findById(id);
    }

    public List<PatientSymptom> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
