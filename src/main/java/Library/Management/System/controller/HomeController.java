package Library.Management.System.controller;

// Import Spring MVC dependencies
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Identifies this class as an MVC controller
@Controller
public class HomeController {

    // Handles HTTP GET requests to the homepage
    @GetMapping("/")
    public String home() {

        // Returns the index.html Thymeleaf template
        return "index";
    }
}
