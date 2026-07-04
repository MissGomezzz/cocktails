package com.angelagomez.barmate.repository;

import com.angelagomez.barmate.model.Cocktail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CocktailRepository extends JpaRepository<Cocktail, Long> {
}