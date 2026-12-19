package com.sabari.orderaudit.service;

import com.sabari.orderaudit.dto.ItemRequest;
import com.sabari.orderaudit.dto.ItemResponse;
import com.sabari.orderaudit.entity.Item;
import com.sabari.orderaudit.repository.ItemRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    public ItemService(ItemRepository itemRepository){
        this.itemRepository=itemRepository;
    }
    private ItemResponse toResponse(Item item) {
        return new ItemResponse(item.getId(), item.getCode(), item.getName(),
                item.getItemType(), item.getUomId(), item.getPackSize(), item.isActive());

    }
    public ItemResponse create(ItemRequest request){
        if(itemRepository.existsByCode(request.code())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Item code already exists");
        }
        Item item=new Item();
        item.setCode(request.code());
        item.setItemType(request.itemType());
        item.setName(request.name());
        item.setPackSize(request.packSize());
        item.setUomId(request.uomId());
        Item saved=itemRepository.save(item);

        return toResponse(saved);
    }
    public List<ItemResponse> findAll() {
        return itemRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }
}
