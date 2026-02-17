package com.example.bestonlinestore.products.repository;

import com.example.bestonlinestore.products.model.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    @Override
    @EntityGraph(attributePaths = "orderdetails")
    List<Product> findAll();

    @Override
    @EntityGraph(attributePaths = "orderdetails")
    Optional<Product> findById(Long productId);

}
