package Library.Management.System.service;

// Import the model and repository
import Library.Management.System.model.Book;
import Library.Management.System.repository.BookRepository;
import Library.Management.System.repository.BookCopyRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

// Handles business logic for book management
@Service
public class BookService {

    private final BookRepository bookRepository;

    private final BookCopyRepository copies;

    // Constructor-based dependency injection
    public BookService(BookRepository bookRepository, BookCopyRepository copies) {
        this.bookRepository = bookRepository;
        this.copies = copies;
    }

    // Retrieve all books from the database
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Add a new book while preventing duplicate ISBNs
    public Book addBook(Book book) {

        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new IllegalArgumentException(
                    "A book with this ISBN already exists."
            );
        }

        return bookRepository.save(book);
    }

    // Retrieve a book using its unique ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Book not found."));
    }

    // Search for books by title
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // Search for books by author
    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    // Search the catalog by title or author
    public List<Book> searchBooks(String keyword) {

        // Display all books if the search is empty
        if (keyword == null || keyword.isBlank()) {
            return bookRepository.findAll();
        }

        // Return matching books
        return bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                        keyword.trim(), keyword.trim());
    }

    @Transactional
    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = bookRepository.findLockedById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found."));

        // Prevent duplicate ISBNs belonging to other books
        if (bookRepository.existsByIsbnAndIdNot(updatedBook.getIsbn(), id)) {
            throw new IllegalArgumentException(
                    "A book with this ISBN already exists.");
        }

        // Update the book information
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setGenre(updatedBook.getGenre());
        existingBook.setPublicationYear(updatedBook.getPublicationYear());

        // Save the updated book
        return bookRepository.saveAndFlush(existingBook);
    }

    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findLockedById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found."));
        if (copies.existsByBookId(id)) {
            throw new IllegalArgumentException("This book cannot be deleted while it has copies.");
        }
        bookRepository.delete(book);
    }
}
