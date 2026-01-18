package com.nikhil.product.repository;

import com.nikhil.product.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByIdAndDeletedFalse(Long id);

    Page<Product> findAllByDeletedFalse(Pageable pageable);
    Page<Product> findByCategoryAndDeletedFalse(String category, Pageable pageable);
    Page<Product> findByDeletedFalseAndNameContaining(String name, Pageable pageable);
}
