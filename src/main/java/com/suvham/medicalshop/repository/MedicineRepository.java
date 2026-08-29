package com.suvham.medicalshop.repository;
import com.suvham.medicalshop.entity.Medicine;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;


public interface MedicineRepository extends JpaRepository<Medicine, Integer> {
    List<Medicine> findByMedicineNameContainingIgnoreCase(String name);
    List<Medicine> findByStockLessThan(Integer stock);
    List<Medicine> findByExpiryDateBefore(LocalDate expiryDate);


}
