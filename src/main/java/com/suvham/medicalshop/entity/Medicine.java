package com.suvham.medicalshop.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


@Entity
@Table(name="medicines")
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "Medicine name cannot be blank")
    private String medicineName;
    @NotBlank(message = "Manufacturer name cannot be blank")
    private String manufacturer;
    @Positive(message = "Price must be greater than 0")
    private double price;
    @Positive(message = "Stock must be greater than 0")
    private Integer stock;
    @Future(message = "Expiry date must be in the future")
    private LocalDate expiryDate;
    @NotNull(message = "Category is required")
    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;

    public Medicine(){}
    public Medicine(String medicineName, String manufacturer, double price,
        Integer stock, LocalDate expiryDate, Category category
    ){
        this.medicineName = medicineName;
        this.manufacturer = manufacturer;
        this.price = price;
        this.stock = stock;
        this.expiryDate = expiryDate;
        this.category = category;
    }
    public Integer getId(){
        return id;
    }
    public void setId(Integer id){
        this.id = id;
    }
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
    public Category getCategory(){
        return category;
    }
    public void setCategory(Category category){
        this.category = category;
    }

}
