package Library.Management.System.repository;

// Import the Book model and Spring Data JPA
import Library.Management.System.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

// Provides database operations for book records
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Search for books by title, ignoring capitalization
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Search for books by author, ignoring capitalization
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Search books by either title or author
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
            String title, String author);

    // Check whether an ISBN already exists
    boolean existsByIsbn(String isbn);

    // Check if another book already uses the ISBN
    boolean existsByIsbnAndIdNot(String isbn, Long id);


}