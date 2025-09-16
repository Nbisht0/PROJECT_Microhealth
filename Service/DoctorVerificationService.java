package com.Healthcare.MicroHealth.Service;

import com.Healthcare.MicroHealth.Model.DoctorVerification;
import com.Healthcare.MicroHealth.Repository.DoctorVerificationRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class DoctorVerificationService {

    private final DoctorVerificationRepository repository;

    public DoctorVerificationService(DoctorVerificationRepository repository) {
        this.repository = repository;
    }


    public DoctorVerification save(DoctorVerification doctor) {
        return repository.save(doctor);
    }

    public Optional<DoctorVerification> findById(Long id) {
        return repository.findById(id);
    }

    public List<DoctorVerification> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
