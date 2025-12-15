package com.clawyn.demomeal.bll.exceptions;

public class MealIngredientNotFoundException extends RuntimeException {
    public MealIngredientNotFoundException(String message) {
        super(message);
    }
}
