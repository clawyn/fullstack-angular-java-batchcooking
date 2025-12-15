package com.clawyn.demomeal.api.models.mealPlan.dtos;


import com.clawyn.demomeal.api.models.recipes.dtos.RecipeDTO;
import com.clawyn.demomeal.api.models.user.UserDTO;
import com.clawyn.demomeal.dl.entities.MealPlan;
import com.clawyn.demomeal.dl.enums.DaysOfWeek;
import com.clawyn.demomeal.dl.enums.TypeOfMeal;

import java.time.LocalDateTime;
import java.util.Date;

public record MealPlanDTO(
        Long id,
        Long recipeId,
        TypeOfMeal typeOfMeal,
        LocalDateTime date,
        boolean isOpen,
        String title
) {
    public static MealPlanDTO fromMealPlan(MealPlan mealPlan) {
        Long recipeId = mealPlan.getRecipe() != null ? mealPlan.getRecipe().getId() : null;
        System.out.println("Recipe ID: " + recipeId);

        return new MealPlanDTO(mealPlan.getId(),
                mealPlan.getRecipe().getId(),
                mealPlan.getTypeOfMeal(),
                mealPlan.getDate(),
                mealPlan.isOpen(),
                mealPlan.getTitle()
        );
    }
}
