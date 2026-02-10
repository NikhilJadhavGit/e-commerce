package com.nikhil.cart.repository;

import com.nikhil.cart.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepo extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserId(String userId);

    void deleteByUserId(String userId);

    Optional<CartItem> findByProductIdAndUserId(Long productId, String userId);
}
