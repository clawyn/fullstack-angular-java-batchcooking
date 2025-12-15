package com.clawyn.demomeal.bll;

import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.MealPlan;
import com.clawyn.demomeal.dl.entities.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MealPlanService {
    MealPlan save(MealPlan mealPlan);

    MealPlan findById(Long id);

    List<MealPlan> findAll();

    void update(Long id, MealPlan mealPlan);

    void deleteById(Long id);

    MealPlan createMeal(MealPlan mealPlan);

    MealPlan completed (Long id);

    MealPlan Uncompleted(Long id);

    List<MealPlan> getCompletedMealPlan();

    List<MealPlan> getUncompletedMealPlan();

    void updateOpen(Long id, MealPlan mealPlan);




}
