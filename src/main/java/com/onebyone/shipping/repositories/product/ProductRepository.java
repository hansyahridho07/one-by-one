package com.onebyone.shipping.repositories.product;

import com.onebyone.shipping.entities.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, ProductRepositoryExtend {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        select p from Product p where p.productId = :id and p.status = 'ACTIVE'
        """)
    Optional<Product> findByProductId(@Param("id") Long id);
}
