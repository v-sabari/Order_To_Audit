package com.sabari.orderaudit.dto;

public record ItemResponse(Long id, String code, String name, String itemType,
                           Long uomId, String packSize, boolean active) { }
