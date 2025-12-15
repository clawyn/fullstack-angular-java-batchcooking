package com.clawyn.demomeal.api.models.security.dtos;

public record UserTokenDTO(
        UserSessionDTO user,
        String token
) {
}
