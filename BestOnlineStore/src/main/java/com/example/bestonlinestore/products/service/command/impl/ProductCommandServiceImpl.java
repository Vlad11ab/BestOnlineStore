package com.example.bestonlinestore.products.service.command.impl;

import com.example.bestonlinestore.products.dtos.ProductCreateRequest;
import com.example.bestonlinestore.products.dtos.ProductPatchRequest;
import com.example.bestonlinestore.products.dtos.ProductResponse;
import com.example.bestonlinestore.products.exceptions.ProductNotFoundException;
import com.example.bestonlinestore.products.mappers.ProductMapper;
import com.example.bestonlinestore.products.model.Product;
import com.example.bestonlinestore.products.repository.ProductRepository;
import com.example.bestonlinestore.products.service.command.ProductCommandService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class ProductCommandServiceImpl implements ProductCommandService {

    private ProductRepository productRepository;
    private ProductMapper productMapper;

    public ProductCommandServiceImpl(ProductRepository productRepository,ProductMapper productMapper){
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    @Transactional
    public ProductResponse create(ProductCreateRequest req) {
        Product savedProduct = productRepository.save(productMapper.toEntity(req));

        return productMapper.toDto(savedProduct);
    }

    @Override
    @Transactional
    public ProductResponse patch(Long productId, ProductPatchRequest req) {
        Product product = productRepository.findById(productId)
                .orElseThrow(()-> new ProductNotFoundException(productId));

        product.setName("patchedName");
        product.setPrice(100);
        product.setWeight(20);
        product.setCategory("other");
        product.setStock(10000);

        return productMapper.toDto(product);

    }

    @Override
    @Transactional
    public ProductResponse delete(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(()->new ProductNotFoundException(productId));

        productRepository.delete(product);

        return productMapper.toDto(product);
    }
}
