package com.gofoods.config;

import com.gofoods.model.FoodItem;
import com.gofoods.repository.FoodItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.PrecisionModel;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final FoodItemRepository foodItemRepository;

    @Override
    public void run(String... args) throws Exception {
        if (foodItemRepository.count() == 0) {
            GeometryFactory geometryFactory = new GeometryFactory(new PrecisionModel(), 4326);

            FoodItem food1 = new FoodItem();
            food1.setName("Margherita Pizza");
            food1.setDescription("Classic delight with 100% real mozzarella cheese.");
            food1.setPrice(new BigDecimal("12.99"));
            food1.setImages(java.util.List.of("https://example.com/pizza.jpg"));
            food1.setLocation(geometryFactory.createPoint(new Coordinate(-74.0060, 40.7128))); // NY
            food1.setPickupAddress("123 Pizza St, NY");
            
            FoodItem food2 = new FoodItem();
            food2.setName("Double Cheeseburger");
            food2.setDescription("Two beef patties, cheese, onions, and pickles.");
            food2.setPrice(new BigDecimal("8.99"));
            food2.setImages(java.util.List.of("https://example.com/burger.jpg"));
            food2.setLocation(geometryFactory.createPoint(new Coordinate(-73.935242, 40.730610)));
            food2.setPickupAddress("456 Burger Ave, NY");
            
            FoodItem food3 = new FoodItem();
            food3.setName("Caesar Salad");
            food3.setDescription("Fresh crisp romaine hearts tossed with Romano cheese.");
            food3.setPrice(new BigDecimal("9.50"));
            food3.setImages(java.util.List.of("https://example.com/salad.jpg"));
            food3.setLocation(geometryFactory.createPoint(new Coordinate(-73.985130, 40.758896)));
            food3.setPickupAddress("789 Salad Blvd, NY");

            foodItemRepository.save(food1);
            foodItemRepository.save(food2);
            foodItemRepository.save(food3);

            System.out.println("Database seeded with sample food items.");
        }
    }
}
