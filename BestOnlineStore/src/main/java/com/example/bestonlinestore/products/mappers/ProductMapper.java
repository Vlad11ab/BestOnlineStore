package com.example.bestonlinestore.products.mappers;

import com.example.bestonlinestore.products.dtos.ProductCreateRequest;
import com.example.bestonlinestore.products.dtos.ProductResponse;
import com.example.bestonlinestore.products.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductCreateRequest req){
        if(req == null) return null;

        return Product.builder()
                .name(req.name())
                .price(req.price())
                .weight(req.weight())
                .category(req.category())
                .stock(req.stock())
                .build();
    }

    public ProductResponse toDto(Product product){

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getWeight(),
                product.getCategory(),
                product.getStock()
        );
    }

}
