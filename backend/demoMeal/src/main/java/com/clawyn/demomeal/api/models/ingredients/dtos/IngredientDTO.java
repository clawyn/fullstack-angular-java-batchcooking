package com.clawyn.demomeal.api.models.ingredients.dtos;

import com.clawyn.demomeal.dl.entities.Ingredient;

public record IngredientDTO(
        Long id,
        String name,
        Long quantity,
        String unit,
        boolean isOpen
) {
    public static IngredientDTO fromIngredient(Ingredient ingredient){
        return new IngredientDTO(ingredient.getId(), ingredient.getName(), ingredient.getQuantity(), ingredient.getUnit(), ingredient.isOpen());
    }
}
