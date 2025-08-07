package com.example.demo.controller;

import com.example.demo.dto.BookDTO;
import com.example.demo.service.implementation.BookServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class BookController {
    private final BookServiceImpl bookServiceImpl;

    public BookController(BookServiceImpl bookServiceImpl){
        this.bookServiceImpl = bookServiceImpl;
    }

    @PostMapping("/books")
    public ResponseEntity<?> addBook(@RequestBody @Valid BookDTO bookDTO){
        return ResponseEntity.ok(bookServiceImpl.addBook(bookDTO));
    }

    @GetMapping("/books")
    public ResponseEntity<List<BookDTO>> allBooks(){
        return ResponseEntity.ok(bookServiceImpl.getAllBooks());
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id){
        return ResponseEntity.ok(bookServiceImpl.getBookById(id));
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id){
        bookServiceImpl.deleteBook(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<?> updateBook(@RequestBody @Valid BookDTO bookDTO, @PathVariable Long id){
        return ResponseEntity.ok(bookServiceImpl.updateBook(bookDTO, id));
    }

    @PatchMapping("/books/{id}")
    public ResponseEntity<?> patchBook(@RequestBody BookDTO bookDTO, @PathVariable Long id){
        return ResponseEntity.ok(bookServiceImpl.patchBook(bookDTO, id));
    }
}
