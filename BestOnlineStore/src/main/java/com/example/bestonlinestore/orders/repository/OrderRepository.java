package com.example.bestonlinestore.orders.repository;

import com.example.bestonlinestore.orders.model.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {

    @EntityGraph(attributePaths = {"user", "orderdetails", "orderdetails.product"}, type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT DISTINCT co FROM Order co")
    List<Order> findAll();

    @Override
    @EntityGraph(attributePaths = "orderdetails")
    Optional<Order> findById(Long orderId);

    @EntityGraph(attributePaths = {"user", "orderdetails", "orderdetails.product"}, type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT DISTINCT co FROM Order co LEFT JOIN co.user c WHERE c.id = :userId")
    Optional<List<Order>> getAllUserOrders(long userId);
}
