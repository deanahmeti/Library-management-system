package Library.Management.System.model;

// Import JPA annotations for database mapping
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.AssertTrue;
import java.time.Year;



// Maps the Book class to a database table
@Entity
@Table(name = "books")
public class Book {

    // Primary key with an automatically generated ID
    // Unique identifier for each book
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Validate the book title
    @NotBlank(message = "Title is required.")
    @Size(max = 255, message = "Title cannot exceed 255 characters.")
    @Column(nullable = false)
    private String title;

    // Validate the author's name
    @NotBlank(message = "Author is required.")
    @Size(max = 255, message = "Author cannot exceed 255 characters.")
    @Column(nullable = false)
    private String author;

    // Validate the book's ISBN
    @NotBlank(message = "ISBN is required.")
    @Size(max = 20, message = "ISBN cannot exceed 20 characters.")
    @Column(nullable = false, unique = true)
    private String isbn;

    // Validate the optional genre
    @Size(max = 100, message = "Genre cannot exceed 100 characters.")
    private String genre;

    // Validate the optional publication year
    @Min(value = 1, message = "Publication year must be positive.")
    private Integer publicationYear;


    // Default constructor required by JPA
    public Book() {
    }


    // Constructor for creating new book objects
    public Book(String title, String author, String isbn,
                String genre, Integer publicationYear) {

        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
        this.publicationYear = publicationYear;
    }


    // Getters provide access to private attributes

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }


    // Setters allow book information to be updated

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }
    // Prevent publication years beyond the current year
    @AssertTrue(message = "Publication year cannot be in the future.")
    public boolean isPublicationYearValid() {
        return publicationYear == null
                || publicationYear <= Year.now().getValue();
    }
}