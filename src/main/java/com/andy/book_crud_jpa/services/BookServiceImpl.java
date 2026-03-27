package com.andy.book_crud_jpa.services;

import com.andy.book_crud_jpa.dtos.BookRequestDto;
import com.andy.book_crud_jpa.dtos.BookResponseDto;
import com.andy.book_crud_jpa.models.AuthorModel;
import com.andy.book_crud_jpa.models.BookModel;
import com.andy.book_crud_jpa.models.PublisherModel;
import com.andy.book_crud_jpa.models.ReviewModel;
import com.andy.book_crud_jpa.repositories.AuthorRepository;
import com.andy.book_crud_jpa.repositories.BookRepository;
import com.andy.book_crud_jpa.repositories.PublisherRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {

    private BookRepository bookRepository;
    private AuthorRepository authorRepository;
    private PublisherRepository publisherRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository, PublisherRepository publisherRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisherRepository = publisherRepository;
    }

     public BookResponseDto mapToDto(BookModel book) {
        return new BookResponseDto(
                book.getId(),
                book.getTitle().trim(),
                book.getPublisher().getName(),
                book.getAuthors()
                        .stream()
                        .map(AuthorModel::getName)
                        .collect(Collectors.toSet()),
                book.getReview().getComment().trim()
        );
    }

    @Override
    @Transactional
    public BookModel addBook(BookRequestDto bookReq) {
        BookModel book = new BookModel();
        PublisherModel publisher = publisherRepository.findById(bookReq.publisher_id()).orElse(null);
        Set<AuthorModel> authors = new HashSet<>(authorRepository.findAllById(bookReq.author_ids()));

        if(publisher == null || authors.isEmpty()) {return null;}

        book.setTitle(bookReq.title());
        book.setPublisher(publisher);
        book.setAuthors(authors);

        ReviewModel review = new ReviewModel();
        review.setComment(bookReq.review());
        review.setBook(book);

        book.setReview(review);

        return bookRepository.save(book);
    }

    @Override
    public BookModel getById(UUID id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void deleteById(UUID id) {
        bookRepository.deleteById(id);
    }
}
