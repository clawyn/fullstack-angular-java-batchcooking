package com.clawyn.demomeal.dl.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ToString
@Getter
public class Ingredient {
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    @Setter
    private Long quantity;

    @Setter
    private String unit;

    @Setter
    private boolean isOpen;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
    @JoinColumn(name = "recipe_id")
    @Setter
    private Recipe recipe;

    public Ingredient(String name, Long quantity, boolean isOpen) {
        this();
        this.name = name;
        this.quantity = quantity;
        this.isOpen = isOpen;
    }

    public Ingredient(String name) {
        this();
        this.name = name;
    }

    public Ingredient( String name, Long quantity) {
        this(name);
        this.quantity = quantity;
    }

    public Ingredient(String name,  Long quantity, String unit) {
        this(name, quantity);
        this.unit = unit;
    }
}
