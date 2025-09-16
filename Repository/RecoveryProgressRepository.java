package com.Healthcare.MicroHealth.Repository;

import com.Healthcare.MicroHealth.Model.RecoveryProgress;
import com.Healthcare.MicroHealth.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecoveryProgressRepository extends JpaRepository<RecoveryProgress, Long> {
    List<RecoveryProgress> findByPatient(User patient);
    List<RecoveryProgress> findByDoctor(User doctor);

    List<RecoveryProgress> findByPatientId(Long patientId);
}
