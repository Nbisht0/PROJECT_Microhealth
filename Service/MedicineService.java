package com.Healthcare.MicroHealth.Service;

import com.Healthcare.MicroHealth.Model.Medicine;
import com.Healthcare.MicroHealth.Repository.MedicineRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class MedicineService {

    private final MedicineRepository repository;

    public MedicineService(MedicineRepository repository) {
        this.repository = repository;
    }


    public Medicine save(Medicine medicine) {
        return repository.save(medicine);
    }

    public Optional<Medicine> findById(Long id) {
        return repository.findById(id);
    }

    public List<Medicine> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
