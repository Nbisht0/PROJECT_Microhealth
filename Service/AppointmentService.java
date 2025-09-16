package com.Healthcare.MicroHealth.Service;

import com.Healthcare.MicroHealth.Model.Appointment;
import com.Healthcare.MicroHealth.Repository.AppointmentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class AppointmentService {

    private final AppointmentRepository repository;

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }


    public Appointment save(Appointment appointment) {
        return repository.save(appointment);
    }

    public Optional<Appointment> findById(Long id) {
        return repository.findById(id);
    }

    public List<Appointment> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
