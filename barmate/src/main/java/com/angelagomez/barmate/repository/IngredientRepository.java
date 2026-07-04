package com.angelagomez.barmate.repository;

import com.angelagomez.barmate.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
}