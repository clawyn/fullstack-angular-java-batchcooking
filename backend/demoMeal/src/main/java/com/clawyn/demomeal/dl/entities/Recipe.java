package com.clawyn.demomeal.dl.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ToString
@Getter
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    @Setter
    private String description;

    @Setter
    private int nbrPeople;

    @Setter
    private boolean isOpen;


    @Setter
    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ingredient> ingredients = new ArrayList<>();


    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL)
    @Setter
    private List<MealPlan> mealPlans;


    public Recipe(String name, String description, int nbrPeople, boolean isOpen) {
        this.name = name;
        this.description = description;
        this.nbrPeople = nbrPeople;
        this.isOpen = isOpen;

    }

    public Recipe(String name, String description, int nbrPeople, boolean isOpen, List<Ingredient> ingredients, List<MealPlan> mealPlans) {
        this(name, description, nbrPeople, isOpen);
        this.ingredients = ingredients;
        this.mealPlans = mealPlans;

    }

    public Recipe(String name, Boolean isOpen) {
        this.name = name;
        this.isOpen = isOpen;
    }

    public Recipe(String name, String description, int nbrPeople) {
        this.name = name;
        this.description = description;
        this.nbrPeople = nbrPeople;
    }
}
