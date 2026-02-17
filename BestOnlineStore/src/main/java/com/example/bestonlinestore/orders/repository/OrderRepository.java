package com.example.bestonlinestore.orders.repository;

import com.example.bestonlinestore.orders.model.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {

    @Override
    @EntityGraph(attributePaths = "orderdetails")
    List<Order> findAll();

    @Override
    @EntityGraph(attributePaths = "orderdetails")
    Optional<Order> findById(Long orderId);
}
