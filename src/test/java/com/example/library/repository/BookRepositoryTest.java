package com.example.library.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.library.entity.Book;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void shouldLoadSampleAuthorsAndBooks() {
        assertThat(authorRepository.findAll()).hasSize(10);
        assertThat(bookRepository.findAll()).hasSize(10);
    }

    @Test
    void shouldReturnBooksWithAuthorsUsingInnerJoin() {
        List<Book> books = bookRepository.findBooksWithAuthors();

        assertThat(books).hasSize(10);
        assertThat(books).allSatisfy(book -> assertThat(book.getAuthor()).isNotNull());
    }

    @Test
    void shouldFindBookByIsbn() {
        assertThat(bookRepository.findByIsbn("9780451524935"))
                .isPresent()
                .get()
                .extracting(Book::getTitle)
                .isEqualTo("1984");
    }
}
