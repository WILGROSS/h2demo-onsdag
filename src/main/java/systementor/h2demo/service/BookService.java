package systementor.h2demo.service;
import systementor.h2demo.model.Book;
import systementor.h2demo.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> findAll() {
        return repo.findAll();
    }

    public List<Book> findBooksByNationality(String nationality) {
        return repo.findAll()
                .stream()
                .filter(b -> b.getAuthor().getNationality().equals(nationality))
                .toList();
    }

    public List<Book> findBooksOverPages(int pages) {
        return repo.findAll()
                .stream()
                .filter(b -> b.getPages() > pages)
                .toList();
    }
}