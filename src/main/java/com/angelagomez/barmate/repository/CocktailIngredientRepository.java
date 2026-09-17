package com.angelagomez.barmate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.angelagomez.barmate.model.CocktailIngredient;

public interface CocktailIngredientRepository extends JpaRepository<CocktailIngredient, Long> {

    List<CocktailIngredient> findByCocktailId(Long cocktailId);
}