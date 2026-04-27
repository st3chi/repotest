package com.example.lostAndFound.api.controller;

import com.example.lostAndFound.app.service.item.ItemService;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Validated
@RequestMapping("/api/items")
public interface ItemController {

    @DeleteMapping("/{id}")
     ResponseEntity<Void> deleteItem(@NotNull @PathVariable Long id);

}
