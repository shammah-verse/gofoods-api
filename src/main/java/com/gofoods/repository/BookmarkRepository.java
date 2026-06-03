package com.gofoods.repository;

import com.gofoods.model.Bookmark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookmarkRepository extends JpaRepository<Bookmark, String> {
    List<Bookmark> findByUserId(String userId);
    List<Bookmark> findByUserIdAndFoodItemId(String userId, String foodItemId);
}
