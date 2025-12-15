package com.clawyn.demomeal.api.controllers;

import com.clawyn.demomeal.api.models.EntityOpenDTO;
import com.clawyn.demomeal.api.models.mealPlan.dtos.MealPlanDTO;
import com.clawyn.demomeal.api.models.recipes.dtos.RecipeDTO;
import com.clawyn.demomeal.api.models.recipes.forms.RecipeForm;
import com.clawyn.demomeal.bll.exceptions.MealIngredientNotFoundException;
import com.clawyn.demomeal.dl.entities.MealPlan;
import com.clawyn.demomeal.dl.entities.Recipe;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.clawyn.demomeal.api.models.CustomPage;
import com.clawyn.demomeal.api.models.ingredients.dtos.IngredientDTO;
import com.clawyn.demomeal.api.models.ingredients.forms.IngredientForm;
import com.clawyn.demomeal.bll.IngredientService;
import com.clawyn.demomeal.dl.entities.Ingredient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ingredients")
public class IngredientController {

    private final IngredientService ingredientService;

    //@PreAuthorize("hasAnyAuthority('ADMIN')")
    @Operation(summary = "Returns all Ingredients")
    @GetMapping
    public ResponseEntity<CustomPage<IngredientDTO>> getAllIngredient(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "10") int size
    ) {
        Page<Ingredient> ingredients = ingredientService.findAll(PageRequest.of(page - 1, size, Sort.by(Sort.Direction.ASC, "id")));
        List<IngredientDTO> ingredientsDTOs = ingredients.getContent().stream()
                .map(IngredientDTO::fromIngredient)
                .toList();
        CustomPage<IngredientDTO> result = new CustomPage<>(ingredientsDTOs, ingredients.getTotalPages(), ingredients.getNumber() + 1);
        return ResponseEntity.ok(result);
    }

    //@PreAuthorize("hasAnyAuthority('ADMIN')")
    @Operation(summary = "Returns a Ingredient with specified id")
    @GetMapping("/{id}")
    public ResponseEntity<IngredientDTO> getIngredientById(@PathVariable Long id) {
        try {
            Ingredient ingredient = ingredientService.findById(id);
            return new ResponseEntity<>(IngredientDTO.fromIngredient(ingredient), HttpStatus.OK);
        } catch (MealIngredientNotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    //@PreAuthorize("hasAnyAuthority('ADMIN')")
    @Operation(summary = "Creates a new Ingredient")
    @PostMapping
    public ResponseEntity<IngredientDTO> createIngredient(
            @Valid @RequestBody IngredientForm ingredientform
    ) {
        Ingredient ingredient = ingredientform.toIngredient();
        ingredientService.createIngredient(ingredient);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Deletes a ingredient with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIngredient(@PathVariable Long id) {
        ingredientService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Updates a ingredient with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<IngredientDTO> updateIngredient(
            @PathVariable Long id,
            @Valid @RequestBody IngredientForm form
    ) {
        Ingredient ingredient = form.toIngredient();

        ingredientService.update(id, ingredient);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Returns all ingredient with open status")
    //@PreAuthorize("hasAuthority('ADMIN') || hasAuthority('MODERATOR')")
    @GetMapping("/open")
    public ResponseEntity<CustomPage<IngredientDTO>> getCompletedIngredient(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "20") int size

    ) {
        List<Ingredient> ingredientOpen = ingredientService.getCompletedIngredient();
        List<IngredientDTO> ingredientDTOs = ingredientOpen.stream()
                .map(IngredientDTO::fromIngredient)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new CustomPage<>(ingredientDTOs, page, size));
    }

    @Operation(summary = "Returns all ingredient with isNotOpen status")
    //@PreAuthorize("hasAuthority('ADMIN') || hasAuthority('MODERATOR')")
    @GetMapping("/isNotOpen")
    public ResponseEntity<CustomPage<IngredientDTO>> getUncompletedIngredient(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "10") int size

    ) {
        List<Ingredient> ingredientIsNotOpen = ingredientService.getUncompletedIngredient();
        List<IngredientDTO> ingredientDTOs = ingredientIsNotOpen.stream()
                .map(IngredientDTO::fromIngredient)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new CustomPage<>(ingredientDTOs, page, size));
    }

    @Operation(summary = "Open a meal plan with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @PutMapping("/{id}/open")
    public ResponseEntity<String> updateIngredientOpenStatus(@PathVariable Long id, @RequestBody EntityOpenDTO dto) {
        Ingredient ingredient = new Ingredient();
        ingredient.setOpen(dto.open());
        ingredientService.updateOpen(id, ingredient);
        return ResponseEntity.ok("Ingredient open status updated");
    }
}
