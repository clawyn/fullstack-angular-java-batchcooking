package com.clawyn.demomeal.bll.exceptions;

public class RecipeWithIngredientDuplicatesException extends RuntimeException {
    public RecipeWithIngredientDuplicatesException(String message) {
        super(message);
    }
}
