package com.gofoods.controller;

import com.gofoods.model.FoodItem;
import com.gofoods.service.FoodItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/foods")
@RequiredArgsConstructor
public class FoodItemController {

    private final FoodItemService foodItemService;

    @GetMapping
    public List<FoodItem> getAll() {
        return foodItemService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodItem> getById(@PathVariable String id) {
        return foodItemService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public FoodItem create(@RequestBody FoodItem foodItem) {
        return foodItemService.create(foodItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodItem> update(@PathVariable String id, @RequestBody FoodItem foodItemDetails) {
        try {
            return ResponseEntity.ok(foodItemService.update(id, foodItemDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        foodItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
