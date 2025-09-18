package com.sprbt.controllers;


import com.sprbt.entity.ProductEntity;
import com.sprbt.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {


    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/saveproduct")
    public ProductEntity saveProduct(@RequestBody ProductEntity product){
        return productService.saveProduct(product);
    }

    @GetMapping("/getProduct")
    public List<ProductEntity> getProducts(){
        return productService.getProducts();
    }
}
