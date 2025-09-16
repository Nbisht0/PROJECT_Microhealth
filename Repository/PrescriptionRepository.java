package com.Healthcare.MicroHealth.Repository;

import com.Healthcare.MicroHealth.Model.Prescription;
import com.Healthcare.MicroHealth.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByPatient(User patient);
}
