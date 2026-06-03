package com.gofoods.service;

import com.gofoods.model.Recipe;
import com.gofoods.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;

    public List<Recipe> getAll() {
        return recipeRepository.findAll();
    }

    public Optional<Recipe> getById(String id) {
        return recipeRepository.findById(id);
    }

    public Recipe create(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    public Recipe update(String id, Recipe recipeDetails) {
        return recipeRepository.findById(id).map(recipe -> {
            recipe.setName(recipeDetails.getName());
            recipe.setDescription(recipeDetails.getDescription());
            recipe.setInstructions(recipeDetails.getInstructions());
            recipe.setImages(recipeDetails.getImages());
            recipe.setTags(recipeDetails.getTags());
            recipe.setIngredients(recipeDetails.getIngredients());
            return recipeRepository.save(recipe);
        }).orElseThrow(() -> new RuntimeException("Recipe not found with id " + id));
    }

    public void delete(String id) {
        recipeRepository.deleteById(id);
    }
}
