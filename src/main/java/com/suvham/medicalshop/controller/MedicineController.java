package com.suvham.medicalshop.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.suvham.medicalshop.dto.MedicineRequest;
import com.suvham.medicalshop.dto.MedicineResponse;
import com.suvham.medicalshop.service.MedicineService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {
    private final MedicineService medicineService;
    
    public MedicineController(MedicineService medicineService){
        this.medicineService = medicineService;
    }

    @PostMapping
    public ResponseEntity<MedicineResponse> saveMedicine(@Valid  @RequestBody MedicineRequest medicineRequest) {
        MedicineResponse savedMedicine = medicineService.saveMedicine(medicineRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMedicine);
    }
    
    @GetMapping
    public List<MedicineResponse> getAllMedicines(@RequestParam(defaultValue = "0")int  page, @RequestParam(defaultValue = "10") int size) {
        return medicineService.getAllMedicines(page, size);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MedicineResponse> getMedicineById(@PathVariable Integer id) {
        Optional<MedicineResponse> medicine = medicineService.getMedicineById(id);

        if (medicine.isPresent()) {
            return ResponseEntity.ok(medicine.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public List<MedicineResponse> findByMedicineNameContainingIgnoreCase(@RequestParam String name) {
        return medicineService.findByMedicineNameContainingIgnoreCase(name);  
    }
    @GetMapping("/low-stock")
    public List<MedicineResponse> findByStockLessThan(@RequestParam Integer stock){
        return medicineService.findByStockLessThan(stock);
    }
    @GetMapping("/expired")
    public List<MedicineResponse> findByExpiryDateBefore() {
        return medicineService.findByExpiryDateBefore(LocalDate.now());
    }
    
    

    @PutMapping("/{id}")
    public ResponseEntity<MedicineResponse> updateMedicine(@PathVariable Integer id, @RequestBody MedicineRequest medicineRequest) {
        MedicineResponse updatedMedicine = medicineService.updateMedicine(id, medicineRequest);
        return ResponseEntity.ok(updatedMedicine);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMedicine(@PathVariable Integer id){
        String message = medicineService.deleteMedicine(id);
        return ResponseEntity.ok(message);
    }
}
