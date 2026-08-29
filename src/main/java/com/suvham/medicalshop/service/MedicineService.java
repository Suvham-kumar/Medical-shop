package com.suvham.medicalshop.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.suvham.medicalshop.entity.Medicine;
import com.suvham.medicalshop.exception.ResourceNotFoundException;
import com.suvham.medicalshop.dto.MedicineRequest;
import com.suvham.medicalshop.dto.MedicineResponse;
import com.suvham.medicalshop.entity.Category;
import com.suvham.medicalshop.repository.CategoryRepository;
import com.suvham.medicalshop.repository.MedicineRepository;
import org.springframework.data.domain.Pageable;

@Service
public class MedicineService {
    private final MedicineRepository medicineRepository;
    private final CategoryRepository categoryRepository;
    
    public MedicineService(MedicineRepository medicineRepository, CategoryRepository categoryRepository){
        this.medicineRepository = medicineRepository;
        this.categoryRepository = categoryRepository;
    }
    public MedicineResponse saveMedicine(MedicineRequest medicineRequest){
        Category category = categoryRepository.findById(medicineRequest.getCategoryId()).orElseThrow(()-> new ResourceNotFoundException("Category not found"));

        Medicine medicine = new Medicine();
        medicine.setCategory(category);
        medicine.setMedicineName(medicineRequest.getMedicineName());
        medicine.setManufacturer(medicineRequest.getManufacturer());
        medicine.setPrice(medicineRequest.getPrice());
        medicine.setStock(medicineRequest.getStock());
        medicine.setExpiryDate(medicineRequest.getExpiryDate());
        Medicine savedMedicine = medicineRepository.save(medicine);
        return convertToResponse(savedMedicine);
    }
    public List<MedicineResponse> getAllMedicines(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<Medicine> medicinePage = medicineRepository.findAll(pageable);
        
        return medicinePage.stream().map(this::convertToResponse).toList();
    }
    public List<MedicineResponse> findByMedicineNameContainingIgnoreCase(String name){
        return medicineRepository.findByMedicineNameContainingIgnoreCase(name).stream().map(this::convertToResponse).toList();
    }
    public Optional<MedicineResponse> getMedicineById(Integer id){

        return medicineRepository.findById(id).map(this::convertToResponse);
    }
    public MedicineResponse updateMedicine(Integer id, MedicineRequest medicineRequest) {

        Medicine existingMedicine = medicineRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Medicine not found"));

        Category category = categoryRepository.findById(medicineRequest.getCategoryId())
            .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        existingMedicine.setMedicineName(medicineRequest.getMedicineName());
        existingMedicine.setManufacturer(medicineRequest.getManufacturer());
        existingMedicine.setPrice(medicineRequest.getPrice());
        existingMedicine.setStock(medicineRequest.getStock());
        existingMedicine.setExpiryDate(medicineRequest.getExpiryDate());
        existingMedicine.setCategory(category);

        Medicine savedMedicine = medicineRepository.save(existingMedicine);

        return convertToResponse(savedMedicine);
    }
    public String deleteMedicine(Integer id){
        medicineRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Medicine not found"));
        medicineRepository.deleteById(id);
        return "Medicine deleted successfully";
    }
    private MedicineResponse convertToResponse(Medicine medicine){
        MedicineResponse medicineResponse = new MedicineResponse();
        medicineResponse.setId(medicine.getId());
        medicineResponse.setMedicineName(medicine.getMedicineName());
        medicineResponse.setManufacturer(medicine.getManufacturer());
        medicineResponse.setPrice(medicine.getPrice());
        medicineResponse.setStock(medicine.getStock());
        medicineResponse.setExpiryDate(medicine.getExpiryDate());
        medicineResponse.setCategoryName(medicine.getCategory().getCategoryName());
        
        return medicineResponse;
    
    }
    public List<MedicineResponse> findByStockLessThan(Integer stock){
        return medicineRepository.findByStockLessThan(stock).stream().map(this::convertToResponse).toList();
    }
    public List<MedicineResponse> findByExpiryDateBefore(LocalDate expiryDate){
        return medicineRepository.findByExpiryDateBefore(expiryDate).stream().map(this::convertToResponse).toList();
    }
    
}

