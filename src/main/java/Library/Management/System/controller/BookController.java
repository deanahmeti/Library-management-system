package Library.Management.System.controller;

// Import the model, service, and Spring MVC dependencies
import Library.Management.System.model.Book;
import Library.Management.System.service.BookService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

//Import server-side validation dependencies
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;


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
    public String listBooks(
            @RequestParam(name = "keyword" , required = false) String keyword,
            Model model) {

        //Retrieve matching books or the entire catalog
        model.addAttribute("books", bookService.searchBooks(keyword));

        // Provide an empty Book object for the submission form
        model.addAttribute("book", new Book());

        //Preserve the search input
        model.addAttribute("keyword", keyword);

        return "books";
    }

    // Register a new book with server-side validation
    @PostMapping("/add")
    public String addBook(
            @Valid @ModelAttribute("book") Book book,
            BindingResult bindingResult,
            Model model) {

        // Check for invalid book information
        if (bindingResult.hasErrors()) {
            model.addAttribute("books", bookService.getAllBooks());
            return "books";
        }

        try {
            // Save the validated book
            bookService.addBook(book);
            return "redirect:/books";

        } catch (IllegalArgumentException e) {

            // Display duplicate ISBN or other service errors
            bindingResult.rejectValue("isbn", "duplicate", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            bindingResult.rejectValue("isbn", "duplicate", "A book with this ISBN already exists.");
        }
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    // Display the edit form for an existing book
    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable("id") Long id, Model model) {

        // Retrieve the selected book
        model.addAttribute("book", requireBook(id));

        model.addAttribute("bookId", id);

        return "edit-book";
    }

    @PostMapping("/update/{id}")
    public String updateBook(
            @PathVariable("id") Long id,
            @Valid @ModelAttribute("book") Book book,
            BindingResult bindingResult,
            Model model) {
        requireBook(id);
        model.addAttribute("bookId", id);
        if (bindingResult.hasErrors()) {
            return "edit-book";
        }

        try {
            bookService.updateBook(id, book);
            return "redirect:/books";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            bindingResult.rejectValue("isbn", "duplicate", "A book with this ISBN already exists.");
        }
        return "edit-book";
    }

    private Book requireBook(Long id) {
        try {
            return bookService.getBookById(id);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    // Handle requests to delete a book
    @PostMapping("/delete/{id}")
    public String deleteBook(
            @PathVariable("id") Long id,
            Model model) {

        try {
            // Delete the selected book
            bookService.deleteBook(id);

            return "redirect:/books";

        } catch (IllegalArgumentException e) {

            // Display the error and reload the catalog
            model.addAttribute("error", e.getMessage());
            model.addAttribute("books", bookService.getAllBooks());
            model.addAttribute("book", new Book());

            return "books";
        }
    }
}
