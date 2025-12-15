package com.clawyn.demomeal.api.models.mealPlan.forms;


import com.clawyn.demomeal.api.models.recipes.dtos.RecipeDTO;
import com.clawyn.demomeal.dl.entities.MealPlan;
import com.clawyn.demomeal.dl.entities.Recipe;
import com.clawyn.demomeal.dl.entities.User;
import com.clawyn.demomeal.dl.enums.DaysOfWeek;
import com.clawyn.demomeal.dl.enums.TypeOfMeal;

import java.time.LocalDateTime;
import java.util.Date;

public record MealPlanForm(

        TypeOfMeal typeOfMeal,
        String title,
        boolean isOpen,
        LocalDateTime date,
        Long recipeId
) {
    public MealPlan toMealplan(Recipe recipe) {
        return new MealPlan(
                recipe,
                this.typeOfMeal,
                false,
                this.date,
                this.title
        );

    }

}
