package com.Healthcare.MicroHealth.Repository;

import com.Healthcare.MicroHealth.Model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
}
