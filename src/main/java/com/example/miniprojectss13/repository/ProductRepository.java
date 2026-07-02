package com.example.miniprojectss13.repository;

import com.example.miniprojectss13.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
