package com.example.library.service;

import com.example.library.entity.Book;
import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    List<Book> getBooksWithAuthors();

    Book getBookById(Long id);

    Book saveBook(Book book);
}
