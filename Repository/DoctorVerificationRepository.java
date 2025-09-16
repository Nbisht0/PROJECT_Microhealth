
package com.Healthcare.MicroHealth.Repository;


import com.Healthcare.MicroHealth.Model.DoctorVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DoctorVerificationRepository extends JpaRepository<DoctorVerification, Long> {
    Optional<DoctorVerification> findByDoctorId(Long doctorId);
}
