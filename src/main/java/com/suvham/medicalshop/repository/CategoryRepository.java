package com.suvham.medicalshop.repository;

import com.suvham.medicalshop.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends  JpaRepository<Category, Integer>{

}
