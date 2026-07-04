package com.angelagomez.barmate.service;

import com.angelagomez.barmate.model.Ingredient;
import com.angelagomez.barmate.repository.IngredientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    // Constructor injection
    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    // Checks if ingredient exists or not
    public Ingredient getIngredientById(Long id) {
        return ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingredient not found with id:" + id));
    }

    // Deletes an ingredient
    public void deleteIngredient(Long id) {
        Ingredient existing = getIngredientById(id);
        ingredientRepository.delete(existing);
    }

    // Finds an ingredient by ID
    public List<Ingredient> getIngredientsByIds(List<Long> ids) {
        return ingredientRepository.findAllById(ids);
    }

}

