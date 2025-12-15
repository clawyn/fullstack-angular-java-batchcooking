package com.clawyn.demomeal.api.models.ingredients.forms;

import com.clawyn.demomeal.dl.entities.Recipe;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.clawyn.demomeal.dl.entities.Ingredient;

public record IngredientForm(
        @NotBlank @Size(max = 100)
        String name,
        @NotNull
        Long quantity,
        String unit

){
    public Ingredient toIngredient() {
        Ingredient ingredient =
                new Ingredient(
                        name,
                        quantity,
                        unit
                );
        ingredient.setOpen(false);
        return ingredient;
    }
}
