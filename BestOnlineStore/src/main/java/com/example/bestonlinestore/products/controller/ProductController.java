package com.example.bestonlinestore.products.controller;

import com.example.bestonlinestore.products.dtos.ProductCreateRequest;
import com.example.bestonlinestore.products.dtos.ProductPatchRequest;
import com.example.bestonlinestore.products.dtos.ProductPutRequest;
import com.example.bestonlinestore.products.dtos.ProductResponse;
import com.example.bestonlinestore.products.service.command.ProductCommandService;
import com.example.bestonlinestore.products.service.query.ProductQueryService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/v1/online-store/products")
public class ProductController {

    private ProductCommandService productCommandService;
    private ProductQueryService productQueryService;

    public ProductController(ProductCommandService productCommandService,ProductQueryService productQueryService){
        this.productCommandService = productCommandService;
        this.productQueryService = productQueryService;
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAll(){
        log.info("HTTP GET /api/v1/online-store/products/all");
        return ResponseEntity.status(HttpStatus.OK).body(productQueryService.getAllProducts());
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long productId) {
        log.info("HTTP GET BY ID /api/v1/online-store/products/{}", productId);
        return ResponseEntity.status(HttpStatus.OK).body(productQueryService.getProductById(productId));
    }

    @PostMapping("/add")
    public ResponseEntity<ProductResponse> add(@Valid @RequestBody ProductCreateRequest product) {
        log.info("HTTP POST /api/v1/online-store/products/add");
        return ResponseEntity.status(HttpStatus.CREATED).body(productCommandService.create(product));
    }

    @PatchMapping("/{productId}")
    public ResponseEntity<ProductResponse> patch(@PathVariable Long productId, @Valid @RequestBody ProductPatchRequest patched) {
        log.info("HTTP PATCH /api/v1/online-store/products/{}", productId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(productCommandService.patch(productId, patched));
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponse> update(@PathVariable Long productId, @Valid @RequestBody ProductPutRequest updated) {
        log.info("HTTP PUT /api/v1/online-store/products/{}", productId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(productCommandService.update(productId, updated));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> delete(@PathVariable Long productId) {
        log.info("HTTP DELETE /api/v1/online-store/products/{}", productId);
        productCommandService.delete(productId);
        return ResponseEntity.noContent().build();
    }
}
