package com.example.bestonlinestore.products.service.query;

import com.example.bestonlinestore.products.dtos.ProductResponse;

import java.util.List;

public interface ProductQueryService {

    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(Long productId);
}
