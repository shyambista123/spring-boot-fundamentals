package com.example.demo.mappers;

import com.example.demo.dto.BookDTO;
import com.example.demo.entities.Book;

public class BookMapper {
    public static BookDTO toDTO(Book book){
        return new BookDTO(book.getTitle(), book.getAuthor());
    }

    public static Book toEntity(BookDTO bookDTO){
        return new Book(bookDTO.getTitle(), bookDTO.getAuthor());
    }
}
