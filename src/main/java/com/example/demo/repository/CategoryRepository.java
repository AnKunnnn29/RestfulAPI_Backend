package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.CategoryEntity;

// Kế thừa JpaRepository để có sẵn các hàm CRUD cơ bản
public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
    
}
