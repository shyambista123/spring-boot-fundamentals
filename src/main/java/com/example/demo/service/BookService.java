package com.example.demo.service;

import com.example.demo.dto.BookDTO;
import com.example.demo.entities.Book;

import java.util.List;

public interface BookService {
    Book addBook(BookDTO bookDTO);

    List<BookDTO> getAllBooks();

    Book getBookById(Long id);

    Book updateBook(BookDTO updatedBook, Long id);

    void deleteBook(Long id);

    Book patchBook(BookDTO updatedBook, Long id);
}
