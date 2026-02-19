package com.example.bestonlinestore.products.service.command;

import com.example.bestonlinestore.products.dtos.ProductCreateRequest;
import com.example.bestonlinestore.products.dtos.ProductPatchRequest;
import com.example.bestonlinestore.products.dtos.ProductResponse;


public interface ProductCommandService {
    ProductResponse create(ProductCreateRequest req);
    ProductResponse patch(Long productId, ProductPatchRequest req);
    ProductResponse delete(Long productId);
}
