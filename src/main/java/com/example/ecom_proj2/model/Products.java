package com.example.ecom_proj2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Products {

    @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String name;
    String description;
    String brand;
    BigDecimal price;
    String category;

    Date releaseDate;
    Boolean productAvailable;
    Integer stockQuantity;

    String imageType;
    String imageName;
    @Lob
    byte[] imageData;

}
