package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> getBooksWithAuthors() {
        return bookRepository.findBooksWithAuthors();
    }

    @Override
    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));
    }

    @Override
    public Book saveBook(Book book) {
        if (book.getId() != null) {
            Book existingBook = getBookById(book.getId());
            existingBook.setTitle(book.getTitle());
            existingBook.setIsbn(book.getIsbn());
            existingBook.setGenre(book.getGenre());
            existingBook.setPrice(book.getPrice());
            existingBook.setAuthor(book.getAuthor());
            return bookRepository.save(existingBook);
        }
        return bookRepository.save(book);
    }
}
