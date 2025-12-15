package com.clawyn.demomeal.bll;

import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface RecipeService {
    Recipe save(Recipe recipe);

    Recipe createRecipe(Recipe recipe);

    Recipe findById(Long id);

    Page<Recipe> findAll(Pageable pageable);

    Page<Recipe> findAllByNameAndIngredient(Pageable pageable, String name, List<String> ingredients);

    void update(Long id, Recipe updateRecipe);

    void deleteById(Long id);

    public void addIngredientsToRecipe(Long recipeId, Long ingredientId);

    public void removeIngredientsFromRecipe(Long recipeId, Long ingredientId);

    Recipe completed(Long id);

    Recipe Uncompleted(Long id);

    List<Recipe> getCompletedRecipe();

    List<Recipe> getUncompletedRecipe();

    void updateOpen(Long id, Recipe recipe);

}
