package systementor.h2demo.service;
import systementor.h2demo.model.Author;
import systementor.h2demo.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository repo;

    public AuthorService(AuthorRepository repo) {
        this.repo = repo;
    }

    public List<Author> findAllAuthors() {
        return repo.findAll();
    }

    public Author findAuthorById(Long id) {
        return repo.findById(id).orElse(null);
    }
}