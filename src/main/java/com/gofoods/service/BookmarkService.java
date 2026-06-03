package com.gofoods.service;

import com.gofoods.model.Bookmark;
import com.gofoods.repository.BookmarkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;

    public List<Bookmark> getAll() {
        return bookmarkRepository.findAll();
    }

    public Optional<Bookmark> getById(String id) {
        return bookmarkRepository.findById(id);
    }

    public List<Bookmark> getByUserId(String userId) {
        return bookmarkRepository.findByUserId(userId);
    }

    public List<Bookmark> getByUserIdAndFoodItemId(String userId, String foodItemId) {
        return bookmarkRepository.findByUserIdAndFoodItemId(userId, foodItemId);
    }

    public Bookmark create(Bookmark bookmark) {
        return bookmarkRepository.save(bookmark);
    }

    public Bookmark update(String id, Bookmark bookmarkDetails) {
        return bookmarkRepository.findById(id).map(bookmark -> {
            bookmark.setUserId(bookmarkDetails.getUserId());
            bookmark.setFoodItemId(bookmarkDetails.getFoodItemId());
            return bookmarkRepository.save(bookmark);
        }).orElseThrow(() -> new RuntimeException("Bookmark not found with id " + id));
    }

    public void delete(String id) {
        bookmarkRepository.deleteById(id);
    }
}
