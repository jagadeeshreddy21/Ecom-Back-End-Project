package com.example.ecom_proj2.services;

import com.example.ecom_proj2.model.Products;
import com.example.ecom_proj2.repos.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    Repository repo;

    public List<Products> getProducts() {
        return repo.findAll();
    }

    public void deleteProductById(int prodId) {
        repo.deleteById(prodId);
    }

    public Products getProductById(int prodId) {
       return repo.findById(prodId).orElse(null);
    }

    public Products updateProducts(Products product, MultipartFile imageFile) throws IOException {

        product.setImageType(imageFile.getContentType());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);
    }
}
