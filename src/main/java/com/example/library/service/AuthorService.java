package com.example.library.service;

import com.example.library.entity.Author;
import java.util.List;

public interface AuthorService {

    List<Author> getAllAuthors();

    Author getAuthorById(Long id);

    Author saveAuthor(Author author);
}
