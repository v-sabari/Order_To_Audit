package com.sabari.orderaudit.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "stock_movement")
public class StockMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long itemId;
    private LocalDate movementDate;
    private BigDecimal qtyIn;
    private BigDecimal qtyOut;
    private BigDecimal unitCost;
    private String sourceType;
    private Long sourceId;
    private LocalDateTime createdAt = LocalDateTime.now();
    private String createdBy = "system";

    protected StockMovement() {
    }

    public StockMovement(Long itemId, LocalDate movementDate, BigDecimal qtyIn, BigDecimal qtyOut, BigDecimal unitCost, String sourceType, Long sourceId) {
        this.itemId = itemId;
        this.movementDate = movementDate;
        this.qtyIn = qtyIn == null ? BigDecimal.ZERO : qtyIn;   // if null use ZERO, otherwise keep the value
        this.qtyOut = qtyOut == null ? BigDecimal.ZERO : qtyOut;   // if null use ZERO, otherwise keep the value
        this.unitCost = unitCost;
        this.sourceType = sourceType;
        this.sourceId = sourceId;
    }

    public Long getId() {
        return id;
    }

    public Long getItemId() {
        return itemId;
    }

    public LocalDate getMovementDate() {
        return movementDate;
    }

    public BigDecimal getQtyIn() {
        return qtyIn;
    }

    public BigDecimal getQtyOut() {
        return qtyOut;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public String getSourceType() {
        return sourceType;
    }

    public Long getSourceId() {
        return sourceId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }
}
