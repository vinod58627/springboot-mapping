package com.sprbt.services;

import com.sprbt.entity.ProductEntity;
import com.sprbt.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductEntity saveProduct(ProductEntity product){
        return productRepository.save(product);
    }

    public List<ProductEntity> getProducts(){
        return productRepository.findAll();
    }
}
