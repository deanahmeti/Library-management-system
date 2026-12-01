package Library.Management.System.controller;

// Import the model, service, and Spring MVC dependencies
import Library.Management.System.model.Book;
import Library.Management.System.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// Handles web requests related to book management
@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    // Constructor-based dependency injection
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Display all books and an empty book submission form
    @GetMapping
    public String listBooks(Model model) {

        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("book", new Book());

        return "books";
    }

    // Process new book submissions from the website
    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book, Model model) {

        try {
            bookService.addBook(book);

        } catch (IllegalArgumentException e) {

            // Display an error if the ISBN already exists
            model.addAttribute("error", e.getMessage());
            model.addAttribute("books", bookService.getAllBooks());
            model.addAttribute("book", book);

            return "books";
        }

        // Redirect to the catalog after saving the book
        return "redirect:/books";
    }
}
