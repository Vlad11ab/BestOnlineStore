package com.example.bestonlinestore.products.service.query.impl;

import com.example.bestonlinestore.products.dtos.ProductResponse;
import com.example.bestonlinestore.products.exceptions.ProductNotFoundException;
import com.example.bestonlinestore.products.mappers.ProductMapper;
import com.example.bestonlinestore.products.model.Product;
import com.example.bestonlinestore.products.repository.ProductRepository;
import com.example.bestonlinestore.products.service.query.ProductQueryService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class ProductQueryServiceImpl implements ProductQueryService {

    private ProductRepository productRepository;
    private ProductMapper productMapper;

    public ProductQueryServiceImpl(ProductRepository productRepository, ProductMapper productMapper){
        this.productRepository = productRepository;
        this.productMapper = productMapper;

//        this.getAllProducts();
//        this.getProductById(1L);
    }

    @Override
    @Transactional
    public List<ProductResponse> getAllProducts() {
        System.out.println("Get All Products: ");
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public ProductResponse getProductById(Long productId) {
        System.out.println("Get Product By Id: ");
        Product product = productRepository.findById(productId)
                .orElseThrow(()-> new ProductNotFoundException(productId));

        return productMapper.toDto(product);
    }
}
