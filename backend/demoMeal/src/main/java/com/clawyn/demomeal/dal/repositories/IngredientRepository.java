package com.clawyn.demomeal.dal.repositories;

import com.clawyn.demomeal.dl.entities.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Optional<Ingredient> findById(Long id);
    boolean existsById(Long id);

    List<Ingredient> findByIsOpen (boolean isOpen);
}
