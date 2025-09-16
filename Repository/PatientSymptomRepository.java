package com.Healthcare.MicroHealth.Repository;

import com.Healthcare.MicroHealth.Model.PatientSymptom;
import com.Healthcare.MicroHealth.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PatientSymptomRepository extends JpaRepository<PatientSymptom, Long> {
    List<PatientSymptom> findByPatient(User patient);
}
