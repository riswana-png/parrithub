package com.parrothub.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.parrothub.entity.User;

@Repository
public interface BuyerRepository extends JpaRepository<User, Long> {

    // Find buyer by email (or username)
    Optional<User> findByEmail(String email);

    // Find all users with role BUYER
    // Assuming your User entity has a "role" field
    List<User> findByRole(String role);
}
