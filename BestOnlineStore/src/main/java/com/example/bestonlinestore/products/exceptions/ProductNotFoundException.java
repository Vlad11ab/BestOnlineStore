package com.example.bestonlinestore.products.exceptions;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long productId) {
        super("PRODUCT_NOT_FOUND_EXCEPTION");
    }
}
