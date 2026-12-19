package com.sabari.orderaudit.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "item")
public class Item {
    @Id                      // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // database generates the id
    private Long id;
    private String code;
    private String name;
    private String itemType;
    private Long uomId;
    private String packSize;
    private boolean active = true;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Item() {

    }

    public Long getId() {
        return id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getItemType() {
        return itemType;
    }

    public void setUomId(Long uomId) {
        this.uomId = uomId;
    }

    public Long getUomId() {
        return uomId;
    }

    public void setPackSize(String packSize) {
        this.packSize = packSize;
    }

    public String getPackSize() {
        return packSize;
    }



    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }



    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
