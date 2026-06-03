package com.gofoods.service;

import com.gofoods.model.FoodItem;
import com.gofoods.repository.FoodItemRepository;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodItemService {

    private final FoodItemRepository foodItemRepository;
    private final GeometryFactory geometryFactory;

    public FoodItemService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
        this.geometryFactory = new GeometryFactory(new PrecisionModel(), 4326);
    }

    public List<FoodItem> getAll() {
        return foodItemRepository.findAll();
    }

    public Optional<FoodItem> getById(String id) {
        return foodItemRepository.findById(id);
    }

    public FoodItem create(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    public FoodItem update(String id, FoodItem foodItemDetails) {
        return foodItemRepository.findById(id).map(foodItem -> {
            foodItem.setName(foodItemDetails.getName());
            foodItem.setDescription(foodItemDetails.getDescription());
            foodItem.setPrice(foodItemDetails.getPrice());
            foodItem.setImages(foodItemDetails.getImages());
            foodItem.setTags(foodItemDetails.getTags());
            foodItem.setPickupAddress(foodItemDetails.getPickupAddress());
            if (foodItemDetails.getLocation() != null) {
                foodItem.setLocation(foodItemDetails.getLocation());
            }
            return foodItemRepository.save(foodItem);
        }).orElseThrow(() -> new RuntimeException("FoodItem not found with id " + id));
    }

    public void delete(String id) {
        foodItemRepository.deleteById(id);
    }

    public List<FoodItem> findNearbyFoodItems(double latitude, double longitude, double radiusInMeters) {
        return foodItemRepository.findNearbyFoodItems(longitude, latitude, radiusInMeters);
    }
}
