package com.clawyn.demomeal.bll.impls;

import com.clawyn.demomeal.bll.RecipeService;
import com.clawyn.demomeal.bll.exceptions.MealIngredientNotFoundException;
import com.clawyn.demomeal.bll.exceptions.MealRecipeNotFoundException;
import com.clawyn.demomeal.dal.repositories.IngredientRepository;
import com.clawyn.demomeal.dal.repositories.RecipeRepository;
import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.Recipe;
import com.clawyn.demomeal.il.filters.specifications.RecipeSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;

    @Override
    public Recipe createRecipe(Recipe recipe) {
        recipe.setIngredients(recipe.getIngredients());
        recipe.setMealPlans(recipe.getMealPlans());
        recipe.setName(recipe.getName());
        recipe.setOpen(recipe.isOpen());
        recipe.setDescription(recipe.getDescription());
        recipe.setNbrPeople(recipe.getNbrPeople());
        recipeRepository.save(recipe);
        return recipe;
    }

    @Override
    public Recipe save(Recipe recipe) {
        if (recipeRepository.existsById(recipe.getId())) {
            throw new RuntimeException("id already exists");
        }
        recipeRepository.save(recipe);
        return recipe;
    }

    @Override
    public Recipe findById(Long id) {
        return recipeRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );
    }

    @Override
    public Page<Recipe> findAllByNameAndIngredient(Pageable pageable, String name, List<String> ingredients) {
        Specification<Recipe> spec = Specification.where(RecipeSpecification.hasNameLike(name))
                .and(RecipeSpecification.joinIngredients())
                .and(RecipeSpecification.hasIngredients(ingredients));
        return recipeRepository.findAll(spec, pageable);
    }

    @Override
    public Page<Recipe> findAll(Pageable pageable) {
        return recipeRepository.findAll(pageable);
    }



    public void update(Long id, Recipe updatedRecipe) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new MealRecipeNotFoundException("recipe no find"));


        recipe.setName(updatedRecipe.getName());
        recipe.setDescription(updatedRecipe.getDescription());
        recipe.setNbrPeople(updatedRecipe.getNbrPeople());


        List<Ingredient> updatedIngredients = new ArrayList<>();

        for (Ingredient updatedIngredient : updatedRecipe.getIngredients()) {
            if (updatedIngredient.getId() == null) {

                updatedIngredient.setRecipe(recipe);
                updatedIngredients.add(updatedIngredient);
            } else {

                Optional<Ingredient> existing = recipe.getIngredients().stream()
                        .filter(i -> i.getId().equals(updatedIngredient.getId()))
                        .findFirst();

                if (existing.isPresent()) {
                    Ingredient ing = existing.get();
                    ing.setName(updatedIngredient.getName());
                    ing.setQuantity(updatedIngredient.getQuantity());
                    ing.setOpen(updatedIngredient.getRecipe().isOpen());
                    updatedIngredients.add(ing);
                } else {

                    updatedIngredient.setRecipe(recipe);
                    updatedIngredients.add(updatedIngredient);
                }
            }
        }


        recipe.getIngredients().clear();
        recipe.getIngredients().addAll(updatedIngredients);

        recipeRepository.save(recipe);
    }


    @Override
    public void deleteById(Long id) {
        if (!recipeRepository.existsById(id)) {
            throw new RuntimeException("id not found");
        }
        recipeRepository.deleteById(id);
    }


    public void addIngredientsToRecipe(Long recipeId, Long ingredientId) {
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new EntityNotFoundException("Recipe not found"));
        Ingredient ingredient = ingredientRepository.findById(ingredientId)
                .orElseThrow(() -> new EntityNotFoundException("Ingredient not found"));
        recipe.getIngredients().add(ingredient);
        recipeRepository.save(recipe);
    }

    public void removeIngredientsFromRecipe(Long recipeId, Long ingredientId) {
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new EntityNotFoundException("Recipe not found"));

        Ingredient ingredient = ingredientRepository.findById(ingredientId)
                .orElseThrow(() -> new EntityNotFoundException("Ingredient not found"));

        recipe.getIngredients().remove(ingredient);
        recipeRepository.save(recipe);
    }

    @Override
    public Recipe completed(Long recipeId) {
        Recipe recipe = recipeRepository.findById(recipeId).orElseThrow(
                () -> new MealRecipeNotFoundException("recipe not found")
        );
        recipe.setOpen(true);
        recipeRepository.save(recipe);
        return recipe;
    }

    @Override
    public Recipe Uncompleted(Long recipeId) {
        Recipe recipe = recipeRepository.findById(recipeId).orElseThrow(
                () -> new MealRecipeNotFoundException("Recipe not found")
        );
        recipe.setOpen(false);
        recipeRepository.save(recipe);
        return recipe;
    }

    @Override
    public List<Recipe> getCompletedRecipe() {
        return recipeRepository.findByIsOpen(true);
    }

    @Override
    public List<Recipe> getUncompletedRecipe() {
        return recipeRepository.findByIsOpen(false);
    }

    @Override
    public void updateOpen(Long id, Recipe recipe) {
        Recipe existingRecipe = recipeRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );

        existingRecipe.setOpen(recipe.isOpen());
        recipeRepository.save(existingRecipe);
    }

    public void validateDuplicateIngredients(Recipe recipe) {
        Set<String> ingredientNames = new HashSet<>();
        for (Ingredient ingredient : recipe.getIngredients()) {
            String name = ingredient.getName().toLowerCase().trim();
            if (!ingredientNames.add(name)) {

                throw new IllegalArgumentException("Deux ingrédients ont le même nom : " + name);
            }
        }
    }
}
