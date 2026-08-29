package com.suvham.medicalshop.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class MedicineRequest {
    @NotBlank(message = "Medicine name cannot be blank")
    private String medicineName;
    @NotBlank(message = "Manufacturer name cannot be blank")
    private String manufacturer;
    @Positive(message = "Price must be greater than 0")
    private double price;
    @Positive(message = "Stok must be greater than 0")
    private Integer stock;
    @Future(message = "Expiry date must be in the future")
    private LocalDate expiryDate;
    @NotNull(message = "Category ID cannot be null")
    private Integer categoryId;

    public String getMedicineName(){
        return medicineName;
    }
    public void setMedicineName(String medicineName){
        this.medicineName = medicineName;
    }
    public String getManufacturer(){
        return manufacturer;
    }
    public void setManufacturer(String manufacturer){
        this.manufacturer = manufacturer;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public Integer getStock(){
        return stock;
    }
    public void setStock(Integer stock){
        this.stock = stock;
    }
    public LocalDate getExpiryDate(){
        return expiryDate;
    }
    public void setExpiryDate(LocalDate expiryDate){
        this.expiryDate = expiryDate;
    }
    public Integer getCategoryId(){
        return categoryId;
    }
    public void setCategoryId(Integer categoryId){
        this.categoryId = categoryId;
    }
}
