package com.Healthcare.MicroHealth.Repository;

import com.Healthcare.MicroHealth.Model.PatientDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PatientDetailsRepository extends JpaRepository<PatientDetails, Long> {
    Optional<PatientDetails> findByPatientId(Long patientId);
}
