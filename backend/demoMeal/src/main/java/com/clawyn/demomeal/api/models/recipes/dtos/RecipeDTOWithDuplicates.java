package com.clawyn.demomeal.api.models.recipes.dtos;

import com.clawyn.demomeal.dl.entities.Recipe;

import java.util.List;

public record RecipeDTOWithDuplicates(
        String message,
        List<String> duplicateNames
){
    public static RecipeDTOWithDuplicates fromRecipeAndDuplicates(List<String> duplicateNames) {
        return new RecipeDTOWithDuplicates(
                "Des doublons ont été trouvés dans les ingrédients",
                duplicateNames
        );
    }
}
