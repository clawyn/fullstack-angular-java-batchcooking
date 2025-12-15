package com.clawyn.demomeal.dl.entities;

import com.clawyn.demomeal.dl.enums.DaysOfWeek;
import com.clawyn.demomeal.dl.enums.TypeOfMeal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ToString
@Getter
public class MealPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Setter
    private TypeOfMeal typeOfMeal;

    @Setter
    private boolean isOpen;

    @Setter
    private LocalDateTime date;

    @Setter
    private String title;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
    @JoinColumn(name = "recipe_id")
    @Setter
    private Recipe recipe;


    public MealPlan( TypeOfMeal typeOfMeal, boolean isOpen) {
        this.typeOfMeal = typeOfMeal;
        this.isOpen = isOpen;
    }

    public MealPlan( TypeOfMeal typeOfMeal, boolean isOpen, Recipe recipe) {
        this( typeOfMeal, isOpen);
        this.recipe = recipe;
    }

    public MealPlan(Recipe recipe, TypeOfMeal typeOfMeal, boolean isOpen, LocalDateTime date) {
        this(typeOfMeal,false,recipe);
        this.date = date;
    }


    public MealPlan(Recipe recipe, TypeOfMeal typeOfMeal, boolean isOpen, LocalDateTime date, String title) {
        this( typeOfMeal,false,recipe);
        this.date = date;
        this.title = title;
    }
}
