package com.example.ecom_proj2.repos;

import com.example.ecom_proj2.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Products,Integer> {
}
