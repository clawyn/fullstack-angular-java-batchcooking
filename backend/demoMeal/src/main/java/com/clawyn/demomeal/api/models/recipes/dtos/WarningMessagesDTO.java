package com.clawyn.demomeal.api.models.recipes.dtos;

import java.util.List;

public record WarningMessagesDTO(
        List<String> warnings
) {
}
