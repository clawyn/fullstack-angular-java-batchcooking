package com.clawyn.demomeal.api.models.recipes.dtos;

import com.clawyn.demomeal.api.models.ingredients.dtos.IngredientDTO;
import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.Recipe;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public record RecipeDTO(
        Long id,
        String name,
        String description,
        int nbrPeople,
        Boolean isOpen,
        Set<IngredientDTO> ingredients,
        List<String> duplicateNames
) {

    public static RecipeDTO fromRecipe(Recipe recipe){
        return new RecipeDTO(
                recipe.getId(),
                recipe.getName(),
                recipe.getDescription(),
                recipe.getNbrPeople(),
                recipe.isOpen(),
                recipe.getIngredients().stream().map(IngredientDTO::fromIngredient).collect(Collectors.toSet()),
                List.of()
        );
    }

    public static RecipeDTO fromRecipeWithDuplicates(List<String> duplicateNames) {
        return new RecipeDTO(
                null,
                null,
                null,
                0,
                null,
                Set.of(),
                duplicateNames
        );
    }
}
