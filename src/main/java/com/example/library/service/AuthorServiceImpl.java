package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.repository.AuthorRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + id));
    }

    @Override
    public Author saveAuthor(Author author) {
        if (author.getId() != null) {
            Author existingAuthor = getAuthorById(author.getId());
            existingAuthor.setName(author.getName());
            existingAuthor.setEmail(author.getEmail());
            existingAuthor.setCountry(author.getCountry());
            return authorRepository.save(existingAuthor);
        }
        return authorRepository.save(author);
    }
}
