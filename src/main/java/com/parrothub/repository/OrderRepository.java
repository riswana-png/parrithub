package com.parrothub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.parrothub.entity.Order;
import com.parrothub.entity.User;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Corrected method: matches 'buyer' field in Order entity
    List<Order> findByBuyerId(Long buyerId);
 // ✅ Find orders for parrots belonging to a specific seller
    @Query("SELECT o FROM Order o WHERE o.parrot.seller = :seller")
    List<Order> findBySeller(@Param("seller") User seller);

}
