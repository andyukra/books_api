package com.andy.book_crud_jpa.services;

import com.andy.book_crud_jpa.dtos.BookRequestDto;
import com.andy.book_crud_jpa.dtos.BookResponseDto;
import com.andy.book_crud_jpa.models.BookModel;

import java.util.UUID;

public interface BookService {
    BookResponseDto mapToDto(BookModel book);
    BookModel addBook(BookRequestDto bookReq);
    BookModel getById(UUID id);
    void deleteById(UUID id);
}
