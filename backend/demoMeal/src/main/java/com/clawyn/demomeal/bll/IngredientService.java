package com.clawyn.demomeal.bll;

import com.clawyn.demomeal.api.models.ingredients.forms.IngredientForm;
import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.Recipe;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface IngredientService {
    Ingredient save(Ingredient ingredient);

    Ingredient findById(Long id);

    Page<Ingredient> findAll(Pageable pageable);

    void update(Long id, Ingredient ingredient);

    void deleteById(Long id);

    Ingredient createIngredient(Ingredient ingredient);

    Ingredient completed (Long id);

    Ingredient Uncompleted(Long id);

    List<Ingredient> getCompletedIngredient();

    List<Ingredient> getUncompletedIngredient();

    void updateOpen(Long id, Ingredient ingredient);
}
