package com.sabari.orderaudit.repository;

import com.sabari.orderaudit.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {
    @Query("SELECT COALESCE(SUM(m.qtyIn), 0) - COALESCE(SUM(m.qtyOut), 0) FROM StockMovement m WHERE m.itemId = :itemId")
    BigDecimal balanceOf(@Param("itemId") Long itemId);
}
