package Library.Management.System.model;

// Import JPA annotations for database mapping
import jakarta.persistence.*;


// Maps the Book class to a database table
@Entity
@Table(name = "books")
public class Book {

    // Primary key with an automatically generated ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Required book information
    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    // Unique ISBN for each book record
    @Column(nullable = false, unique = true)
    private String isbn;

    // Additional book information
    private String genre;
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
}