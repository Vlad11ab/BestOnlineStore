package com.example.bestonlinestore.products.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductCreateRequest(

        @NotBlank
        String name,

        @NotNull
        Integer price,

        @NotNull
        Integer weight,

        @NotBlank
        String category,

        @NotNull
        Integer stock
){}
