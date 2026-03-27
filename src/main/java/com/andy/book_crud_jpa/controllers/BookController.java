package com.andy.book_crud_jpa.controllers;

import com.andy.book_crud_jpa.dtos.BookRequestDto;
import com.andy.book_crud_jpa.dtos.BookResponseDto;
import com.andy.book_crud_jpa.models.BookModel;
import com.andy.book_crud_jpa.services.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/book")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        BookModel response = bookService.getById(id);
        if(response == null) return ResponseEntity.notFound().build();
        BookResponseDto responseDto = bookService.mapToDto(response);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody @Valid BookRequestDto book) {

        BookModel response = bookService.addBook(book);
        if(response == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("autor/es o editorial no encontrada");

        BookResponseDto responseDto = bookService.mapToDto(response);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDto.id())
                .toUri();

        return ResponseEntity.created(location).build();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        bookService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
