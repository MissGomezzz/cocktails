package com.angelagomez.barmate.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.angelagomez.barmate.model.Ingredient;
import com.angelagomez.barmate.model.IngredientType;
import com.angelagomez.barmate.repository.IngredientRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final IngredientRepository ingredientRepository;

    public DataSeeder(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    @Override
    public void run(String... args) {
        if (ingredientRepository.count() == 0) {
            ingredientRepository.save(new Ingredient("Vodka", IngredientType.ALCOHOL, 40.0));
            ingredientRepository.save(new Ingredient("White Rum", IngredientType.ALCOHOL, 37.5));
            ingredientRepository.save(new Ingredient("Gin", IngredientType.ALCOHOL, 40.0));
            ingredientRepository.save(new Ingredient("Tequila", IngredientType.ALCOHOL, 38.0));
            ingredientRepository.save(new Ingredient("Triple Sec", IngredientType.ALCOHOL, 30.0));

            ingredientRepository.save(new Ingredient("Tonic Water", IngredientType.OTHER, null));
            ingredientRepository.save(new Ingredient("Cola", IngredientType.OTHER, null));
            ingredientRepository.save(new Ingredient("Soda Water", IngredientType.OTHER, null));
            ingredientRepository.save(new Ingredient("Sugar", IngredientType.OTHER, null));

            ingredientRepository.save(new Ingredient("Lime", IngredientType.FRUIT, null));
            ingredientRepository.save(new Ingredient("Lemon", IngredientType.FRUIT, null));
            ingredientRepository.save(new Ingredient("Mint", IngredientType.FRUIT, null));
        }
    }
}

