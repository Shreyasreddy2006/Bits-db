package com.example.library.repository;

import com.example.library.entity.Book;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    @Query("select b from Book b inner join fetch b.author order by b.title")
    List<Book> findBooksWithAuthors();
}
