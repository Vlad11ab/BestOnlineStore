package com.example.bestonlinestore.users.repository;

import com.example.bestonlinestore.users.model.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Override
    @EntityGraph(attributePaths = {"orders"})
    List<User> findAll();

    @Override
    @EntityGraph(attributePaths = "orders")
    Optional<User> findById(Long userId);

    @Query("select (count(u)>0) from User u where lower(u.email) = :email")
    boolean existsByEmailJPQL(@Param("email") String email);
}
