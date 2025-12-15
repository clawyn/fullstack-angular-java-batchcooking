package com.clawyn.demomeal.api.controllers;

import com.clawyn.demomeal.api.models.EntityOpenDTO;
import com.clawyn.demomeal.api.models.ingredients.forms.IngredientForm;
import com.clawyn.demomeal.api.models.recipes.dtos.RecipeDTOWithDuplicates;
import com.clawyn.demomeal.api.models.recipes.dtos.WarningMessagesDTO;
import com.clawyn.demomeal.bll.IngredientService;
import com.clawyn.demomeal.bll.exceptions.MealRecipeNotFoundException;
import com.clawyn.demomeal.bll.exceptions.RecipeWithIngredientDuplicatesException;
import com.clawyn.demomeal.dal.repositories.RecipeRepository;
import com.clawyn.demomeal.dl.entities.Ingredient;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.clawyn.demomeal.api.models.CustomPage;
import com.clawyn.demomeal.api.models.recipes.dtos.RecipeDTO;
import com.clawyn.demomeal.api.models.recipes.forms.RecipeForm;
import com.clawyn.demomeal.bll.RecipeService;
import com.clawyn.demomeal.dl.entities.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService recipeService;
    private final IngredientService ingredientService;
    private final RecipeRepository recipeRepository;
    List<String> warningMessages = new ArrayList<>();


    @Operation(summary = "Returns all recipes with or without name and/or ingredients")
    @GetMapping
    public ResponseEntity<CustomPage<RecipeDTO>> getRecipeByNameAndIngredients(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "20") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) List<String> ingredients
    ) {
        Page<Recipe> recipes = recipeService.findAllByNameAndIngredient(PageRequest.of(
                page - 1, size, Sort.by(Sort.Direction.ASC, "id")
        ), name, ingredients);
        List<RecipeDTO> recipesDTOs = recipes.getContent().stream()
                .map(RecipeDTO::fromRecipe)
                .collect(Collectors.toList());
        CustomPage<RecipeDTO> result = new CustomPage<>(recipesDTOs, recipes.getTotalPages(), recipes.getNumber() + 1);
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Returns a recipe with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR', 'USER')")
    @GetMapping("/{id}")
    public ResponseEntity<RecipeDTO> getRecipeById(@PathVariable Long id) {
        try {
            Recipe recipe = recipeService.findById(id);
            return new ResponseEntity<>(RecipeDTO.fromRecipe(recipe), HttpStatus.OK);
        } catch (MealRecipeNotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @Operation(summary = "Creates a new recipe")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    @PostMapping
    public ResponseEntity<?> createRecipe(
            @Valid @RequestBody RecipeForm form
    ) {
        Recipe recipe = form.toRecipe();
        List<IngredientForm> ingredients = form.ingredients();

        List<Ingredient> createIngredients = new ArrayList<>();
        Set<String> ingredientNames = new HashSet<>();


        List<String> duplicateNames = new ArrayList<>();

        for (IngredientForm ingredientForm : ingredients) {
            Ingredient ingredient = ingredientForm.toIngredient();


            if (ingredientNames.contains(ingredient.getName())) {
                duplicateNames.add(ingredient.getName());
            } else {

                ingredient.setQuantity(ingredientForm.quantity());
                ingredient.setRecipe(recipe);
                createIngredients.add(ingredient);
                ingredientNames.add(ingredient.getName());
            }
        }

        if (!duplicateNames.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(RecipeDTOWithDuplicates.fromRecipeAndDuplicates(duplicateNames));
        }

        recipe.setIngredients(createIngredients);
        Recipe savedRecipe = recipeService.createRecipe(recipe);

        return ResponseEntity.status(HttpStatus.CREATED).body(RecipeDTO.fromRecipe(savedRecipe));
    }

    @Operation(summary = "Deletes a recipe with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable Long id) {
        recipeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Returns all recipe with open status")
    //@PreAuthorize("hasAuthority('ADMIN') || hasAuthority('MODERATOR')")
    @GetMapping("/open")
    public ResponseEntity<CustomPage<RecipeDTO>> getCompletedRecipe(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "20") int size

    ) {
        List<Recipe> recipesOpen = recipeService.getCompletedRecipe();
        List<RecipeDTO> recipeDTOs = recipesOpen.stream()
                .map(RecipeDTO::fromRecipe)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new CustomPage<>(recipeDTOs, page, size));
    }

    @Operation(summary = "Returns all recipe with isNotOpen status")
    //@PreAuthorize("hasAuthority('ADMIN') || hasAuthority('MODERATOR')")
    @GetMapping("/isNotOpen")
    public ResponseEntity<CustomPage<RecipeDTO>> getUncompletedRecipe(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "20") int size

    ) {
        List<Recipe> recipesIsNotOpen = recipeService.getUncompletedRecipe();
        List<RecipeDTO> recipeDTOs = recipesIsNotOpen.stream()
                .map(RecipeDTO::fromRecipe)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new CustomPage<>(recipeDTOs, page, size));
    }

    @Operation(summary = "Open a recipe with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR','USER')")
    @PutMapping("/{id}/open")
    public ResponseEntity<String> updateRecipeOpenStatus(@PathVariable Long id, @RequestBody EntityOpenDTO dto) {
        Recipe recipe = new Recipe();
        recipe.setOpen(dto.open());
        recipeService.updateOpen(id, recipe);
        return ResponseEntity.ok("Recipe open status updated");
    }

    @Operation(summary = "Updates a recipe with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRecipe(
            @PathVariable Long id,
            @Valid @RequestBody RecipeForm form
    ) {
        Recipe recipe = form.toRecipe();
        List<IngredientForm> ingredients = form.ingredients();

        List<Ingredient> newIngredients = new ArrayList<>();

        for (IngredientForm ingredientForm : ingredients) {
            Ingredient ingredient = ingredientForm.toIngredient();

            ingredient = ingredientService.createIngredient(ingredient);
            newIngredients.add(ingredient);
        }

        recipe.setIngredients(newIngredients);

        recipeService.update(id, recipe);

        return ResponseEntity.noContent().build();
    }

}
