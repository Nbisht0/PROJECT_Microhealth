package com.Healthcare.MicroHealth.Repository;

import com.Healthcare.MicroHealth.Model.Appointment;
import com.Healthcare.MicroHealth.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatient(User patient);
    List<Appointment> findByDoctor(User doctor);
}
