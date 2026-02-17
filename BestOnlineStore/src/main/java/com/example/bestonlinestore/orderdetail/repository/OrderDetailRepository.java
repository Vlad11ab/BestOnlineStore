package com.example.bestonlinestore.orderdetail.repository;

import com.example.bestonlinestore.orderdetail.model.OrderDetail;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail,Long> {

    @Override
    @EntityGraph(attributePaths = "product")
    List<OrderDetail> findAll();

    @Override
    @EntityGraph(attributePaths = "product")
    Optional<OrderDetail> findById(Long OrderDetailId);
}
