package com.sabari.orderaudit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ItemRequest (
        @NotBlank
        String code,

        @NotBlank
        String name,

        @NotBlank
        @Pattern(regexp = "RAW|PACKAGING|FINISHED")
        String itemType,

        @NotNull
        Long uomId,


        String packSize




){ }


