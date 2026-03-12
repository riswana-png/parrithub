package com.parrothub.repository;

import com.parrothub.entity.Cart;
import com.parrothub.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {

    // Find all cart items for a specific buyer
    List<Cart> findAllByBuyer(User buyer);

    // Delete all cart items for a specific buyer
    void deleteAllByBuyer(User buyer);
}
