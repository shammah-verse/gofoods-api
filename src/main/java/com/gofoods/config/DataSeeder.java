package com.gofoods.config;

import com.gofoods.model.FoodItem;
import com.gofoods.model.Recipe;
import com.gofoods.repository.FoodItemRepository;
import com.gofoods.repository.RecipeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(FoodItemRepository foodItemRepository, RecipeRepository recipeRepository) {
        return args -> {
            if (foodItemRepository.count() == 0 && recipeRepository.count() == 0) {
                System.out.println("Seeding database with sample products and recipes...");

                // Seed 4 Food Items
                FoodItem ramen = new FoodItem();
                ramen.setName("Authentic Tonkotsu Ramen");
                ramen.setDescription("A beautiful, vibrant bowl of ramen with a soft-boiled egg, rich broth, and fresh scallions.");
                ramen.setPrice(new BigDecimal("12.99"));
                ramen.setImages(List.of("/images/ramen_bowl_1780492624274.png"));
                ramen.setTags(List.of("Japanese", "Soup", "Noodles"));
                ramen.setPickupAddress("123 Tokyo St, Downtown");

                FoodItem salad = new FoodItem();
                salad.setName("Fresh Quinoa Avocado Salad");
                salad.setDescription("A fresh, colorful quinoa salad with avocado, cherry tomatoes, and microgreens in a modern ceramic bowl.");
                salad.setPrice(new BigDecimal("9.50"));
                salad.setImages(List.of("/images/quinoa_salad_1780492649841.png"));
                salad.setTags(List.of("Healthy", "Vegan", "Salad"));
                salad.setPickupAddress("456 Green Way, Westside");

                FoodItem pizza = new FoodItem();
                pizza.setName("Artisan Margherita Pizza");
                pizza.setDescription("A fresh artisan margherita pizza with bubbling mozzarella and fresh basil leaves.");
                pizza.setPrice(new BigDecimal("14.00"));
                pizza.setImages(List.of("/images/pizza_1780492772928.png"));
                pizza.setTags(List.of("Italian", "Pizza", "Vegetarian"));
                pizza.setPickupAddress("789 Napoli Blvd");

                FoodItem smoothie = new FoodItem();
                smoothie.setName("Berry Chia Smoothie Bowl");
                smoothie.setDescription("A healthy and vibrant smoothie bowl topped with fresh strawberries, blueberries, chia seeds, and coconut flakes.");
                smoothie.setPrice(new BigDecimal("7.99"));
                smoothie.setImages(List.of("/images/smoothie_bowl_1780492794876.png"));
                smoothie.setTags(List.of("Breakfast", "Healthy", "Fruit"));
                smoothie.setPickupAddress("101 Sunrise Ave");

                foodItemRepository.saveAll(Arrays.asList(ramen, salad, pizza, smoothie));

                // Seed 4 Recipes
                Recipe steak = new Recipe();
                steak.setName("Perfect Medium-Rare Steak");
                steak.setDescription("A delicious, perfectly cooked medium-rare steak with garlic butter and rosemary, plated beautifully.");
                steak.setInstructions("1. Season steak generously with salt and pepper.\n2. Heat a cast iron skillet until smoking.\n3. Add oil and sear steak for 3 mins per side.\n4. Add butter, garlic, and rosemary, baste for 1 min.\n5. Rest for 5 mins before slicing.");
                steak.setImages(List.of("/images/steak_plate_1780492670285.png"));
                steak.setTags(List.of("Dinner", "Beef", "Keto"));
                steak.setIngredients(List.of("Ribeye Steak", "Salt", "Pepper", "Butter", "Garlic", "Rosemary"));

                Recipe cake = new Recipe();
                cake.setName("Decadent Chocolate Lava Cake");
                cake.setDescription("A rich, creamy slice of chocolate lava cake with vanilla ice cream and fresh berries.");
                cake.setInstructions("1. Preheat oven to 400°F.\n2. Melt chocolate and butter.\n3. Whisk eggs and sugar, then fold in chocolate mix.\n4. Add flour and mix until just combined.\n5. Bake in ramekins for 12 minutes.");
                cake.setImages(List.of("/images/chocolate_cake_1780492710016.png"));
                cake.setTags(List.of("Dessert", "Chocolate", "Baking"));
                cake.setIngredients(List.of("Dark Chocolate", "Butter", "Eggs", "Sugar", "Flour"));

                Recipe sushi = new Recipe();
                sushi.setName("Homemade Sushi Rolls");
                sushi.setDescription("A modern, aesthetic presentation of sushi rolls on a dark slate plate with soy sauce and wasabi.");
                sushi.setInstructions("1. Cook sushi rice and season with vinegar.\n2. Lay out nori on a bamboo mat.\n3. Spread rice evenly, leaving a 1-inch border.\n4. Add fillings (tuna, avocado, cucumber).\n5. Roll tightly and slice into 8 pieces.");
                sushi.setImages(List.of("/images/sushi_plate_1780492814978.png"));
                sushi.setTags(List.of("Japanese", "Seafood", "Dinner"));
                sushi.setIngredients(List.of("Sushi Rice", "Nori", "Tuna", "Avocado", "Cucumber", "Soy Sauce"));

                Recipe pancakes = new Recipe();
                pancakes.setName("Fluffy Breakfast Pancakes");
                pancakes.setDescription("A stack of fluffy pancakes with dripping maple syrup and fresh fruits, bright morning light.");
                pancakes.setInstructions("1. Whisk dry ingredients together.\n2. In another bowl, mix wet ingredients.\n3. Combine both and let rest for 5 mins.\n4. Cook on a buttered skillet until bubbles form, then flip.\n5. Serve with syrup and berries.");
                pancakes.setImages(List.of("/images/pancakes_1780492846601.png"));
                pancakes.setTags(List.of("Breakfast", "Sweet", "Classic"));
                pancakes.setIngredients(List.of("Flour", "Milk", "Eggs", "Baking Powder", "Maple Syrup", "Berries"));

                recipeRepository.saveAll(Arrays.asList(steak, cake, sushi, pancakes));

                System.out.println("Database seeding completed!");
            }
        };
    }
}
