package com.clawyn.demomeal.api.controllers;

import com.clawyn.demomeal.api.models.CustomPage;
import com.clawyn.demomeal.api.models.EntityOpenDTO;
import com.clawyn.demomeal.api.models.mealPlan.dtos.MealPlanDTO;
import com.clawyn.demomeal.api.models.mealPlan.forms.MealPlanForm;
import com.clawyn.demomeal.api.models.recipes.dtos.RecipeDTO;
import com.clawyn.demomeal.bll.RecipeService;
import com.clawyn.demomeal.bll.exceptions.MealMealPlanNotFoundException;
import com.clawyn.demomeal.dl.entities.MealPlan;
import com.clawyn.demomeal.dl.entities.Recipe;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.clawyn.demomeal.bll.MealPlanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/mealPlan")
public class MealPlanController {

    private final MealPlanService mealPlanService;
    private final RecipeService recipeService;

    @Operation(summary = "Returns all meal Plans")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR', 'USER')")
    @GetMapping
    public ResponseEntity<List<MealPlanDTO>> getAllMealPlans() {
        List<MealPlan> mealPlans = mealPlanService.findAll();
        List<MealPlanDTO> mealPlanDTOs = mealPlans.stream()
                .map(MealPlanDTO::fromMealPlan)
                .toList();
        return new ResponseEntity<>(mealPlanDTOs, HttpStatus.OK);
    }

    @Operation(summary = "Returns a mealPlans with specified id")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR', 'USER')")
    @GetMapping("/{id}")
    public ResponseEntity<MealPlanDTO> getMealPlanById(@PathVariable Long id) {
        try {
            MealPlan mealPlan = mealPlanService.findById(id);
            return new ResponseEntity<>(MealPlanDTO.fromMealPlan(mealPlan), HttpStatus.OK);
        } catch (MealMealPlanNotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @Operation(summary = "Updates a mealPlan details with specified id")
    //@PreAuthorize("hasAnyAuthority('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<MealPlanDTO> updateMealPlan(
            @PathVariable Long id,
            @Valid @RequestBody MealPlanForm mealPlanForm
    ) {
        Recipe recipe = recipeService.findById(mealPlanForm.recipeId());
        MealPlan mealPlan = mealPlanForm.toMealplan(recipe);
        mealPlanService.update(id, mealPlan);
        return ResponseEntity.noContent().build();
    }

    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    @Operation(summary = "Creates a new meal plan")
    @PostMapping
    public ResponseEntity<MealPlanDTO> createMealPlan(
            @Valid @RequestBody MealPlanForm mealPlanForm
    ) {
        Recipe recipe = recipeService.findById(mealPlanForm.recipeId());
        MealPlan mealPlan = mealPlanForm.toMealplan(recipe);
        mealPlanService.createMeal(mealPlan);

        MealPlanDTO mealPlanDTO = MealPlanDTO.fromMealPlan(mealPlan);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mealPlanDTO);
    }

    @Operation(summary = "Deletes a meal plan with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMealPlan(@PathVariable Long id) {
        mealPlanService.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    @Operation(summary = "Returns all MealPlan with isNotOpen status")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    @GetMapping("/isNotOpen")
    public ResponseEntity<CustomPage<MealPlanDTO>> getUncompletedMealPlan(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "10") int size

    ) {
        List<MealPlan> mealPlanIsNotOpen = mealPlanService.getUncompletedMealPlan();
        List<MealPlanDTO> mealPlanDTOs = mealPlanIsNotOpen.stream()
                .map(MealPlanDTO::fromMealPlan)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new CustomPage<>(mealPlanDTOs, page, size));
    }

    @Operation(summary = "Returns all MealPlan with open status")
    //@PreAuthorize("hasAuthority('ADMIN') || hasAuthority('MODERATOR')")
    @GetMapping("/open")
    public ResponseEntity<CustomPage<MealPlanDTO>> getCompletedMealPlan(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "10") int size

    ) {
        List<MealPlan> mealPlanOpen = mealPlanService.getCompletedMealPlan();
        List<MealPlanDTO> mealPlanDTOs = mealPlanOpen.stream()
                .map(MealPlanDTO::fromMealPlan)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new CustomPage<>(mealPlanDTOs, page, size));
    }

    @Operation(summary = "Open a meal plan with specified id (if exists)")
    //@PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR','USER')")
    @PutMapping("/{id}/open")
    public ResponseEntity<String> updateMealPlanOpenStatus(@PathVariable Long id, @RequestBody EntityOpenDTO dto) {
        MealPlan mealPlan = new MealPlan();
        mealPlan.setOpen(dto.open());
        mealPlanService.updateOpen(id, mealPlan);
        return ResponseEntity.ok("MealPlan open status updated");
    }
}
