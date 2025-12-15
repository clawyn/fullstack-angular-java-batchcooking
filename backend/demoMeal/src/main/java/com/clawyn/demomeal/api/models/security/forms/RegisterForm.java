package com.clawyn.demomeal.api.models.security.forms;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.clawyn.demomeal.dl.entities.User;

public record RegisterForm(
        @NotBlank @Size(max = 150)
        String email,
        @NotBlank
        String password,
        @NotBlank @Size(max = 123)
        String Name
) {

    public User toUser() {
        return new User(
                this.Name,
                this.email,
                this.password
        );
    }
}
