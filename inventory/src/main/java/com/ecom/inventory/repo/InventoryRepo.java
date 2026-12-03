package com.ecom.inventory.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ecom.inventory.entity.Inventory;

public interface InventoryRepo extends JpaRepository<Inventory, Long>
{
    @Query("""
                SELECT COUNT(i) > 0 FROM Inventory i
                WHERE LOWER(REPLACE(i.productSku, ' ', '')) = LOWER(REPLACE(:productSku, ' ', ''))
            """)
    boolean existsByProductSku(@Param("productSku") String productSku);
}
