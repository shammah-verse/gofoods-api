package com.gofoods.repository;

import com.gofoods.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, String> {
    
    @Query(value = "SELECT * FROM food_items f " +
           "WHERE ST_DWithin(f.location::geography, ST_SetSRID(ST_Point(:longitude, :latitude), 4326)::geography, :radiusInMeters)", 
           nativeQuery = true)
    List<FoodItem> findNearbyFoodItems(@Param("longitude") double longitude, 
                                       @Param("latitude") double latitude, 
                                       @Param("radiusInMeters") double radiusInMeters);
}
