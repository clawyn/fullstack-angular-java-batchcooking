package com.clawyn.demomeal.bll.impls;

import com.clawyn.demomeal.bll.MealPlanService;
import com.clawyn.demomeal.bll.exceptions.MealIngredientNotFoundException;
import com.clawyn.demomeal.dal.repositories.MealPlanRepository;
import com.clawyn.demomeal.dal.repositories.RecipeRepository;
import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.MealPlan;
import com.clawyn.demomeal.dl.entities.Recipe;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MealPlanServiceImpl implements MealPlanService {
    private final MealPlanRepository mealPlanRepository;


    @Override
    public MealPlan createMeal(MealPlan mealPlan) {
        mealPlan.setOpen(false);
        mealPlan.setTitle(mealPlan.getTitle());
        mealPlan.setTypeOfMeal(mealPlan.getTypeOfMeal());
        mealPlan.setDate(mealPlan.getDate());
        mealPlanRepository.save(mealPlan);
        return mealPlan;
    }

    @Override
    public MealPlan completed(Long mealPlanId) {
        MealPlan mealPlan = mealPlanRepository.findById(mealPlanId).orElseThrow(
                () -> new MealIngredientNotFoundException("Meal Plan not found")
        );
        mealPlan.setOpen(true);
        mealPlanRepository.save(mealPlan);
        return mealPlan;
    }

    @Override
    public MealPlan Uncompleted(Long mealPlanId) {
        MealPlan mealPlan = mealPlanRepository.findById(mealPlanId).orElseThrow(
                () -> new MealIngredientNotFoundException("meal Plan not found")
        );
        mealPlan.setOpen(false);
        mealPlanRepository.save(mealPlan);
        return mealPlan;
    }

    @Override
    public List<MealPlan> getCompletedMealPlan() {
        return mealPlanRepository.findByIsOpen(true);
    }

    @Override
    public List<MealPlan> getUncompletedMealPlan() {
        return mealPlanRepository.findByIsOpen(false);
    }

    @Override
    public MealPlan save(MealPlan mealPlan) {
        if (mealPlanRepository.existsById(mealPlan.getId())) {
            throw new RuntimeException("id already exists");
        }
        mealPlanRepository.save(mealPlan);
        return mealPlan;
    }

    @Override
    public MealPlan findById(Long id) {
        return mealPlanRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );
    }



    @Override
    public List<MealPlan> findAll() { return mealPlanRepository.findAll();}

    @Override
    public void update(Long id, MealPlan mealPlan) {
        MealPlan existingMealPlan = mealPlanRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );
        existingMealPlan.setOpen(mealPlan.isOpen());
        existingMealPlan.setTypeOfMeal(mealPlan.getTypeOfMeal());
        existingMealPlan.setRecipe(mealPlan.getRecipe());
        mealPlanRepository.save(existingMealPlan);
    }

    @Override
    public void deleteById(Long id) {
        if (!mealPlanRepository.existsById(id)) {
            throw new RuntimeException("id not found");
        }
        mealPlanRepository.deleteById(id);
    }

    @Override
    public void updateOpen(Long id, MealPlan mealPlan) {
        MealPlan existingMealPlan = mealPlanRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );

        existingMealPlan.setOpen(mealPlan.isOpen());
        mealPlanRepository.save(existingMealPlan);
    }

}
