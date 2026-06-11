package com.gofoods.config;

import com.gofoods.model.FoodItem;
import com.gofoods.model.Recipe;
import com.gofoods.repository.FoodItemRepository;
import com.gofoods.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final FoodItemRepository foodItemRepository;
    private final RecipeRepository recipeRepository;

    @Async
    @EventListener(ApplicationReadyEvent.class)
    public void seedDatabaseOnStartup() {
        try {
            // Provide a safe execution back-off window for the remote database connection to stabilize
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            log.error("Data seeding sleep interrupted", e);
            Thread.currentThread().interrupt();
        }

        if (foodItemRepository.count() == 0 && recipeRepository.count() == 0) {
            log.info("Database is empty. Seeding initial data...");

            GeometryFactory geometryFactory = new GeometryFactory(new PrecisionModel(), 4326);

            // Create Food Items
            FoodItem ramen = new FoodItem();
            ramen.setName("Authentic Tonkotsu Ramen");
            ramen.setDescription("Rich pork broth with fresh noodles, soft boiled egg, and tender chashu.");
            ramen.setPrice(new BigDecimal("14.99"));
            ramen.setImages(List.of("/images/ramen_bowl.png"));
            ramen.setTags(List.of("Japanese", "Noodles", "Dinner"));
            ramen.setPickupAddress("123 Ramen St, New York, NY 10001");
            ramen.setLocation(geometryFactory.createPoint(new Coordinate(-74.0060, 40.7128)));

            FoodItem salad = new FoodItem();
            salad.setName("Fresh Quinoa Avocado Salad");
            salad.setDescription("Healthy and refreshing salad with organic quinoa, fresh avocado, and citrus dressing.");
            salad.setPrice(new BigDecimal("11.50"));
            salad.setImages(List.of("/images/quinoa_salad.png"));
            salad.setTags(List.of("Healthy", "Vegan", "Lunch"));
            salad.setPickupAddress("456 Green Way, Brooklyn, NY 11201");
            salad.setLocation(geometryFactory.createPoint(new Coordinate(-73.9878, 40.6931)));

            FoodItem pizza = new FoodItem();
            pizza.setName("Artisan Margherita Pizza");
            pizza.setDescription("Wood-fired pizza with San Marzano tomatoes, fresh mozzarella, and basil.");
            pizza.setPrice(new BigDecimal("18.00"));
            pizza.setImages(List.of("/images/pizza.png"));
            pizza.setTags(List.of("Italian", "Pizza", "Dinner"));
            pizza.setPickupAddress("789 Little Italy, New York, NY 10013");
            pizza.setLocation(geometryFactory.createPoint(new Coordinate(-73.9973, 40.7192)));

            FoodItem smoothie = new FoodItem();
            smoothie.setName("Berry Chia Smoothie Bowl");
            smoothie.setDescription("Antioxidant-rich smoothie bowl topped with fresh berries, coconut flakes, and chia seeds.");
            smoothie.setPrice(new BigDecimal("9.99"));
            smoothie.setImages(List.of("/images/smoothie_bowl.png"));
            smoothie.setTags(List.of("Breakfast", "Healthy", "Dessert"));
            smoothie.setPickupAddress("321 Morning Ave, Queens, NY 11101");
            smoothie.setLocation(geometryFactory.createPoint(new Coordinate(-73.9352, 40.7306)));

            foodItemRepository.saveAll(Arrays.asList(ramen, salad, pizza, smoothie));
            log.info("Seeded 4 Food Items.");

            // Create Recipes
            Recipe steak = new Recipe();
            steak.setName("Perfect Medium-Rare Steak");
            steak.setDescription("Learn the secret to cooking a restaurant-quality steak at home.");
            steak.setInstructions("1. Let steak rest at room temp. 2. Season generously. 3. Sear on high heat. 4. Baste with butter. 5. Rest before slicing.");
            steak.setIngredients(List.of("Ribeye Steak", "Kosher Salt", "Black Pepper", "Butter", "Garlic", "Thyme"));
            steak.setImages(List.of("/images/steak_plate.png"));
            steak.setTags(List.of("Dinner", "Beef", "High Protein"));

            Recipe cake = new Recipe();
            cake.setName("Decadent Chocolate Lava Cake");
            cake.setDescription("A rich, gooey chocolate dessert that is surprisingly easy to make.");
            cake.setInstructions("1. Melt chocolate and butter. 2. Whisk eggs and sugar. 3. Combine and add flour. 4. Bake at 400F for 12 mins.");
            cake.setIngredients(List.of("Dark Chocolate", "Butter", "Eggs", "Sugar", "Flour"));
            cake.setImages(List.of("/images/chocolate_cake.png"));
            cake.setTags(List.of("Dessert", "Baking", "Chocolate"));

            Recipe sushi = new Recipe();
            sushi.setName("Homemade Sushi Rolls");
            sushi.setDescription("Step-by-step guide to making delicious maki rolls at home.");
            sushi.setInstructions("1. Prepare sushi rice. 2. Lay nori on bamboo mat. 3. Spread rice. 4. Add fillings. 5. Roll tightly and slice.");
            sushi.setIngredients(List.of("Sushi Rice", "Nori Seaweed", "Fresh Salmon", "Avocado", "Cucumber", "Rice Vinegar"));
            sushi.setImages(List.of("/images/sushi_plate.png"));
            sushi.setTags(List.of("Japanese", "Seafood", "Lunch"));

            Recipe pancakes = new Recipe();
            pancakes.setName("Fluffy Breakfast Pancakes");
            pancakes.setDescription("Classic American diner-style pancakes, tall and fluffy.");
            pancakes.setInstructions("1. Whisk dry ingredients. 2. Mix wet ingredients. 3. Combine gently. 4. Cook on buttered griddle.");
            pancakes.setIngredients(List.of("All-purpose Flour", "Milk", "Eggs", "Baking Powder", "Sugar", "Butter", "Maple Syrup"));
            pancakes.setImages(List.of("/images/pancakes.png"));
            pancakes.setTags(List.of("Breakfast", "Sweet", "Classic"));

            recipeRepository.saveAll(Arrays.asList(steak, cake, sushi, pancakes));
            log.info("Seeded 4 Recipes.");
            log.info("Database seeding completed successfully.");
        } else {
            log.info("Database already contains records. Skipping seed process.");
        }
    }
}
