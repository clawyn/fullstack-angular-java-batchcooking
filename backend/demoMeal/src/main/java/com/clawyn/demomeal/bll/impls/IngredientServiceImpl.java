package com.clawyn.demomeal.bll.impls;

import com.clawyn.demomeal.api.models.ingredients.forms.IngredientForm;
import com.clawyn.demomeal.bll.IngredientService;
import com.clawyn.demomeal.bll.exceptions.MealIngredientNotFoundException;
import com.clawyn.demomeal.dal.repositories.IngredientRepository;
import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.Recipe;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IngredientServiceImpl implements IngredientService {
    private final IngredientRepository ingredientRepository;

    @Override
    public Ingredient createIngredient(Ingredient ingredient) {
        ingredient.setName(ingredient.getName());
        ingredient.setQuantity(ingredient.getQuantity());
        ingredient.setOpen(ingredient.isOpen());
        ingredient.setUnit(ingredient.getUnit());
        ingredientRepository.save(ingredient);
        return ingredient;
    }

    @Override
    public Ingredient completed(Long ingredientId) {
        Ingredient ingredient = ingredientRepository.findById(ingredientId).orElseThrow(
                () -> new MealIngredientNotFoundException("Ingredient not found")
        );
        ingredient.setOpen(true);
        ingredientRepository.save(ingredient);
        return ingredient;
    }

    @Override
    public Ingredient Uncompleted(Long IngredientId) {
        Ingredient ingredient = ingredientRepository.findById(IngredientId).orElseThrow(
                () -> new MealIngredientNotFoundException("Ingredient not found")
        );
        ingredient.setOpen(false);
        ingredientRepository.save(ingredient);
        return ingredient;
    }

    @Override
    public List<Ingredient> getCompletedIngredient() {
        return ingredientRepository.findByIsOpen(true);
    }

    @Override
    public List<Ingredient> getUncompletedIngredient() {
        return ingredientRepository.findByIsOpen(false);
    }

    @Override
    public Ingredient save(Ingredient ingredient) {
        if (ingredientRepository.existsById(ingredient.getId())){
            throw new RuntimeException("id already exists");
        }
        ingredientRepository.save(ingredient);
        return ingredient;
    }

    @Override
    public Ingredient findById(Long id) {
        return ingredientRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );
    }

    @Override
    public Page<Ingredient> findAll(Pageable pageable) {
        return ingredientRepository.findAll(pageable);
    }

    @Override
    public void update(Long id, Ingredient ingredient) {
        Ingredient existigIngredient = ingredientRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );
        existigIngredient.setName(ingredient.getName());
        existigIngredient.setQuantity(ingredient.getQuantity());
        existigIngredient.setUnit(ingredient.getUnit());
        existigIngredient.setOpen(ingredient.isOpen());
        ingredientRepository.save(existigIngredient);

    }

    @Override
    public void deleteById(Long id) {
        if (!ingredientRepository.existsById(id)){
            throw new RuntimeException("id not found");
        }
        ingredientRepository.deleteById(id);
    }

    @Override
    public void updateOpen(Long id, Ingredient ingredient) {
        Ingredient existingIngredient = ingredientRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );

        existingIngredient.setOpen(ingredient.isOpen());
        ingredientRepository.save(existingIngredient);
    }


}
