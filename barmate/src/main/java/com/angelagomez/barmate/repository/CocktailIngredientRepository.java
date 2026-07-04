package com.angelagomez.barmate.repository;

import com.angelagomez.barmate.model.CocktailIngredient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CocktailIngredientRepository extends JpaRepository<CocktailIngredient, Long> {

    List<CocktailIngredient> findByCocktailId(Long cocktailId);
}