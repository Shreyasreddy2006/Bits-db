package com.example.library.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void shouldReturnBooksWithAuthors() {
        Author author = new Author("Author", "author@example.com", "India");
        Book book = new Book("Book", "ISBN-1", "Fiction", BigDecimal.valueOf(250), author);
        when(bookRepository.findBooksWithAuthors()).thenReturn(List.of(book));

        List<Book> books = bookService.getBooksWithAuthors();

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getAuthor().getName()).isEqualTo("Author");
        verify(bookRepository).findBooksWithAuthors();
    }

    @Test
    void shouldSaveNewBook() {
        Author author = new Author("Author", "author@example.com", "India");
        Book book = new Book("Book", "ISBN-2", "Fiction", BigDecimal.valueOf(300), author);
        when(bookRepository.save(book)).thenReturn(book);

        Book savedBook = bookService.saveBook(book);

        assertThat(savedBook.getTitle()).isEqualTo("Book");
        verify(bookRepository).save(book);
    }
}
