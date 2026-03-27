package com.andy.book_crud_jpa.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;
import java.util.UUID;

public record BookRequestDto(
        @NotBlank String title,
        @NotNull UUID publisher_id,
        @NotNull Set<UUID> author_ids,
        @NotBlank String review
) {
}
