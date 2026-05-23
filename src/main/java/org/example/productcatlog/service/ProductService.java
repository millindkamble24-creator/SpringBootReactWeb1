package org.example.productcatlog.service;


import org.example.productcatlog.model.Product;
import org.example.productcatlog.repo.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductByCategory(Long categoryid){
        return productRepository.findByCategoryId(categoryid);

    }
}
