package com.clawyn.demomeal.api.models.recipes.forms;

import com.clawyn.demomeal.api.models.ingredients.forms.IngredientForm;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.clawyn.demomeal.dl.entities.Recipe;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record RecipeForm(
        @NotBlank @Size(max = 100)
        String name,
        String description,
        int nbrPeople,
        List<IngredientForm>ingredients
) {
        public Recipe toRecipe(){
                Recipe recipe =
                        new Recipe(
                        name,
                        description,
                        nbrPeople
                );
                recipe.setOpen(false);
            return recipe;
        }

}
