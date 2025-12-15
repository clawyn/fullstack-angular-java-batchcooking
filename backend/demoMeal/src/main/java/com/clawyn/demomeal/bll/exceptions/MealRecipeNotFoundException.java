package com.clawyn.demomeal.bll.exceptions;

public class MealRecipeNotFoundException extends RuntimeException {
    public MealRecipeNotFoundException(String message) {
        super(message);
    }
}
