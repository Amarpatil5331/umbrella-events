package com.umbrellaevent.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.umbrellaevent.entity.ProductStock;

@Repository
public interface ProductStockRepository extends JpaRepository<ProductStock, UUID> {
    Optional<ProductStock> findByBarcode(String barcode);

    List<ProductStock> findByProductNameContainingIgnoreCase(String productName);
    boolean existsByBarcode(String barcode);

    @Query("""
        SELECT ps
        FROM ProductStock ps
        JOIN ps.purchase p
        WHERE ps.stockQuantity > 0
          AND LOWER(p.productName) LIKE LOWER(CONCAT('%', :productName, '%'))
        ORDER BY p.purchaseDate DESC
        """)
    List<ProductStock> searchAvailableStockByProductName(
            @Param("productName") String productName
    );
}
