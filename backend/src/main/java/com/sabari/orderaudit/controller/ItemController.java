package com.sabari.orderaudit.controller;

import com.sabari.orderaudit.dto.ItemRequest;
import com.sabari.orderaudit.dto.ItemResponse;
import com.sabari.orderaudit.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {
    private  final ItemService itemService;
    public ItemController(ItemService itemService){
        this.itemService=itemService;
    }
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public ItemResponse create(@Valid @RequestBody ItemRequest itemRequest){
        return  itemService.create(itemRequest);
    }
    @GetMapping
    public List<ItemResponse> findAll(){
        return itemService.findAll();
    }
}
