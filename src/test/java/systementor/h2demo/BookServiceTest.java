package systementor.h2demo;
import org.springframework.transaction.annotation.Transactional;
import systementor.h2demo.model.Author;
import systementor.h2demo.model.Book;
import systementor.h2demo.repository.AuthorRepository;
import systementor.h2demo.repository.BookRepository;
import systementor.h2demo.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class BookServiceTest {
    @Autowired
    private AuthorRepository authorRepo;

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private BookService bookService;

    private Author uncleBob;
    private Author fowler;
    private Author fleming;
    private Author king;
    private Author usAuthorA;
    private Author ukAuthorB;

    @BeforeEach
    void setup() {
        bookRepo.deleteAll();
        authorRepo.deleteAll();

        // Författare
        uncleBob = authorRepo.save(new Author("Robert C. Martin", 1952, "USA"));
        fowler   = authorRepo.save(new Author("Martin Fowler",      1963, "UK"));
        fleming  = authorRepo.save(new Author("Ian Fleming",      1908, "UK"));
        king     = authorRepo.save(new Author("Stephen King",       1947, "USA"));
        usAuthorA = authorRepo.save(new Author("Author A", 1970, "USA"));
        ukAuthorB = authorRepo.save(new Author("Author B", 1980, "UK"));

        // Böcker
        bookRepo.save(new Book("Clean Code",         450, uncleBob));
        bookRepo.save(new Book("Clean Architecture", 350, uncleBob));
        bookRepo.save(new Book("Refactoring",        480, fowler));

        bookRepo.save(new Book("Casino Royale",       213, fleming));

        bookRepo.save(new Book("IT",                 1000, king));
        bookRepo.save(new Book("The Shining",        450,  king));

        bookRepo.save(new Book("Book 1",             200, usAuthorA));
        bookRepo.save(new Book("Book 2",             300, usAuthorA));
        bookRepo.save(new Book("Book 3",             150, ukAuthorB));
    }

    // Boktester
    @Test
    void canFetchAllBooks() {
        List<Book> allBooks = bookService.findAll();
        assertEquals(9, allBooks.size());
    }

    @Test
    void canFilterBooksByNationality() {
        var result = bookService.findBooksByNationality("USA");
        assertEquals(6, result.size());
    }

    @Test
    void findBooksOverPagesWorks() {
        var result = bookService.findBooksOverPages(400);
        assertEquals(4, result.size());
    }

    // Författartester
    @Test
    void canFetchAuthorById() {
        Author authorFound = authorRepo.findById(fleming.getId()).orElse(null);
        assertNotNull(authorFound);
        assertEquals("Ian Fleming", authorFound.getFullName());
        assertEquals(1908, authorFound.getBirthYear());
        assertEquals("UK", authorFound.getNationality());
    }

    @Test
    void AuthorShouldContainBooks() {
        Author authorFound = authorRepo.findById(king.getId()).orElseThrow();
        assertEquals(2, authorFound.getBooks().size());
    }

    @Test
    void canFilterBooksByAuthorNationality_SeparateDataset() {
        var results = bookService.findBooksByNationality("USA");

        assertTrue(results.stream()
                .allMatch(b -> b.getAuthor().getNationality().equals("USA")));
    }
}
