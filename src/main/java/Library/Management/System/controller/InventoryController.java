package Library.Management.System.controller;

import Library.Management.System.service.BookService;
import Library.Management.System.service.InventoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventory;
    private final BookService books;

    public InventoryController(InventoryService inventory, BookService books) {
        this.inventory = inventory;
        this.books = books;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", books.getAllBooks());
        model.addAttribute("copies", inventory.listCopies());
        model.addAttribute("checkedOutIds", inventory.checkedOutCopyIds());
        return "inventory";
    }

    @PostMapping("/add")
    public String add(@RequestParam("bookId") Long bookId, RedirectAttributes flash) {
        try {
            inventory.addCopy(bookId);
            flash.addFlashAttribute("notice", "Copy added.");
        } catch (IllegalArgumentException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/inventory";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes flash) {
        try {
            inventory.deleteCopy(id);
            flash.addFlashAttribute("notice", "Copy deleted.");
        } catch (IllegalArgumentException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/inventory";
    }
}
