package com.gofoods.controller;

import com.gofoods.model.Bookmark;
import com.gofoods.service.BookmarkService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bookmarks")
@RequiredArgsConstructor
public class BookmarkController {

    private final BookmarkService bookmarkService;

    @GetMapping
    public List<Bookmark> getAll(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String foodItemId) {
        if (userId != null && foodItemId != null) {
            return bookmarkService.getByUserIdAndFoodItemId(userId, foodItemId);
        } else if (userId != null) {
            return bookmarkService.getByUserId(userId);
        }
        return bookmarkService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bookmark> getById(@PathVariable String id) {
        return bookmarkService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Bookmark create(@RequestBody Bookmark bookmark) {
        return bookmarkService.create(bookmark);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bookmark> update(@PathVariable String id, @RequestBody Bookmark bookmarkDetails) {
        try {
            return ResponseEntity.ok(bookmarkService.update(id, bookmarkDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        bookmarkService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
