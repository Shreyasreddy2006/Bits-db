package com.example.library.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.library.entity.Author;
import com.example.library.repository.AuthorRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    @Test
    void shouldReturnAllAuthors() {
        Author author = new Author("Test Author", "test@example.com", "India");
        when(authorRepository.findAll()).thenReturn(List.of(author));

        List<Author> authors = authorService.getAllAuthors();

        assertThat(authors).hasSize(1);
        verify(authorRepository).findAll();
    }

    @Test
    void shouldSaveNewAuthor() {
        Author author = new Author("New Author", "new@example.com", "India");
        when(authorRepository.save(author)).thenReturn(author);

        Author savedAuthor = authorService.saveAuthor(author);

        assertThat(savedAuthor.getEmail()).isEqualTo("new@example.com");
        verify(authorRepository).save(author);
    }

    @Test
    void shouldUpdateExistingAuthorWithoutLosingRelationships() {
        Author incomingAuthor = new Author("Updated Name", "updated@example.com", "India");
        incomingAuthor.setId(1L);

        Author existingAuthor = new Author("Old Name", "old@example.com", "India");
        existingAuthor.setId(1L);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(existingAuthor));
        when(authorRepository.save(existingAuthor)).thenReturn(existingAuthor);

        Author updatedAuthor = authorService.saveAuthor(incomingAuthor);

        assertThat(updatedAuthor.getName()).isEqualTo("Updated Name");
        assertThat(updatedAuthor.getEmail()).isEqualTo("updated@example.com");
        verify(authorRepository).save(existingAuthor);
    }
}
