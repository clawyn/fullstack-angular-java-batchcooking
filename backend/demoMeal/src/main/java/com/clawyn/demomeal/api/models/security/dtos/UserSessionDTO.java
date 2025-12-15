package com.clawyn.demomeal.api.models.security.dtos;


import com.clawyn.demomeal.dl.entities.User;
import com.clawyn.demomeal.dl.enums.UserRole;

public record UserSessionDTO(
        Long id,
        UserRole userRole,
        String name
) {

    public static UserSessionDTO fromUser(User user) {
        return new UserSessionDTO(user.getId(), user.getUserRole(), user.getName());
    }
}
