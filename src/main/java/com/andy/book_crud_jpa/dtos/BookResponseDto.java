package com.andy.book_crud_jpa.dtos;

import java.util.Set;
import java.util.UUID;

public record BookResponseDto(
        UUID id,
        String title,
        String publisher,
        Set<String> authors,
        String review
) {
}
