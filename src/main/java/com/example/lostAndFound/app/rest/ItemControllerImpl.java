package com.example.lostAndFound.app.rest;

import com.example.lostAndFound.api.controller.ItemController;
import com.example.lostAndFound.api.exception.ItemNotFoundException;
import com.example.lostAndFound.app.service.item.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ItemControllerImpl implements ItemController {

    public final ItemService itemService;

    public ResponseEntity<Void> deleteItem(Long id) {
        boolean deleted = itemService.deleteItemById(id);
        if (!deleted) {
            throw new  ItemNotFoundException("item not found");
        }

        return ResponseEntity.noContent().build();
    }
}
