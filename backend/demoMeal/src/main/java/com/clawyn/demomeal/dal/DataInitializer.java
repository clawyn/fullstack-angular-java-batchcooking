package com.clawyn.demomeal.dal;

import com.clawyn.demomeal.dal.repositories.IngredientRepository;
import com.clawyn.demomeal.dal.repositories.MealPlanRepository;
import com.clawyn.demomeal.dal.repositories.RecipeRepository;
import com.clawyn.demomeal.dal.repositories.UserRepository;
import com.clawyn.demomeal.dl.entities.Ingredient;
import com.clawyn.demomeal.dl.entities.MealPlan;
import com.clawyn.demomeal.dl.entities.Recipe;
import com.clawyn.demomeal.dl.entities.User;
import com.clawyn.demomeal.dl.enums.DaysOfWeek;
import com.clawyn.demomeal.dl.enums.TypeOfMeal;
import com.clawyn.demomeal.dl.enums.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;
    private final MealPlanRepository mealPlanRepository;

    @Override
    public void run(String... args) throws Exception {
        saveDefaultUsers();
    }

    private void saveDefaultUsers() {
        if (userRepository.count() == 0) {
            String defaultPassword = "password";
            List<User> usersList = List.of(
                    new User(
                            "Claire",
                            "claire@gmail.com",
                            passwordEncoder.encode(defaultPassword),
                            UserRole.ADMIN
                    ),
                    new User(
                            "Mathias",
                            "math@gmail.com",
                            passwordEncoder.encode(defaultPassword),
                            UserRole.USER
                    )

            );
            userRepository.saveAll(usersList);
        }
    }
}
