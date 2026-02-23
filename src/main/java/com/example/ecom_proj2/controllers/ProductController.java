package com.example.ecom_proj2.controllers;

import com.example.ecom_proj2.model.Products;
import com.example.ecom_proj2.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
    @Autowired
    ProductService ps;

    @GetMapping("/products")
    public ResponseEntity<List<Products>> getProducts()
    {
        List<Products> product=ps.getProducts();
        return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @GetMapping("/product/{prodId}")
    public ResponseEntity<Products> getProductById(@PathVariable  int prodId)
    {
        Products product=ps.getProductById(prodId);
        if(product !=null){
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @DeleteMapping("/product/{prodId}")
    public void deleteProductById(@PathVariable  int prodId)
    {
        ps.deleteProductById(prodId);
    }

    @PostMapping("/product")
    public ResponseEntity<?> updateProducts(@RequestPart  Products product,
                                            @RequestPart MultipartFile imageFile)
    {
        try{
            Products product1 = ps.updateProducts(product,imageFile);
            return new ResponseEntity<>(product1,HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }


    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int productId)
    {
        Products product= ps.getProductById(productId);
        byte[] imageFile=product.getImageData();

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);


    }





}
