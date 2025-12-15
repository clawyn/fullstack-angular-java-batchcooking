package com.clawyn.demomeal.il.filters.specifications;

import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.Recipe;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class RecipeSpecification {
    public static Specification<Recipe> hasNameLike(String name) {
        return (root, query, criteriaBuilder) ->
                (name == null) ? criteriaBuilder.conjunction() :
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Recipe> hasIngredients(List<String> ingredients) {
        return (root, query, criteriaBuilder) -> {
            if (ingredients == null || ingredients.isEmpty()) {
                return criteriaBuilder.conjunction();
            }

            Join<Recipe, Ingredient> ingredientJoin = root.join("ingredients");
            return ingredientJoin.get("name").in(ingredients);
        };
    }

    public static Specification<Recipe> joinIngredients() {
        return (root, query, criteriaBuilder) -> {
            if (query.getResultType() != Long.class) {
                root.fetch("ingredients", JoinType.LEFT);
            }
            return criteriaBuilder.conjunction();
        };
    }
}
