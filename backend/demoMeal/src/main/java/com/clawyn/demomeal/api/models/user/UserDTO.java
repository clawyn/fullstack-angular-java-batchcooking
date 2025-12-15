package com.clawyn.demomeal.api.models.user;

import com.clawyn.demomeal.dl.entities.User;

public record UserDTO(
        Long id,
        String name
) {
    public static UserDTO fromUser(User user) {
        return new UserDTO(user.getId(), user.getName());
    }
}
