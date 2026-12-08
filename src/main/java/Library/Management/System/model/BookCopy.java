package Library.Management.System.model;

import jakarta.persistence.*;

@Entity
@Table(name = "book_copies")
public class BookCopy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    protected BookCopy() {}

    public BookCopy(Book book) {
        this.book = book;
    }

    public Long getId() { return id; }
    public Book getBook() { return book; }
}
