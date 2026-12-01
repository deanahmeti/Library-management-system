package Library.Management.System.controller;

// Import the model, service, and Spring MVC dependencies
import Library.Management.System.model.Book;
import Library.Management.System.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;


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

    // Display the edit form for an existing book
    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable("id") Long id, Model model) {

        // Retrieve the selected book
        model.addAttribute("book", bookService.getBookById(id));

        model.addAttribute("bookId", id);

        return "edit-book";
    }

    // Process changes to an existing book
    @PostMapping("/update/{id}")
    public String updateBook(
            @PathVariable("id") Long id,
            @ModelAttribute Book book,
            Model model) {

        try {
            // Save the updated book information
            bookService.updateBook(id, book);

            return "redirect:/books";

        } catch (IllegalArgumentException e) {

            // Display the error and preserve submitted information
            model.addAttribute("error", e.getMessage());
            model.addAttribute("book", book);
            model.addAttribute("bookId", id);

            return "edit-book";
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
