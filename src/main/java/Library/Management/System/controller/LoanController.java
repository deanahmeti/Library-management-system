package Library.Management.System.controller;

import Library.Management.System.service.InventoryService;
import Library.Management.System.service.LoanService;
import Library.Management.System.service.MemberService;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/loans")
public class LoanController {
    private final LoanService loans;
    private final InventoryService inventory;
    private final MemberService members;

    public LoanController(LoanService loans, InventoryService inventory, MemberService members) {
        this.loans = loans;
        this.inventory = inventory;
        this.members = members;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("loans", loans.listLoans());
        model.addAttribute("availableCopies", inventory.availableCopies());
        model.addAttribute("members", members.listMembers());
        return "loans";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam("copyId") Long copyId, @RequestParam("memberId") Long memberId,
                           RedirectAttributes flash) {
        try {
            loans.checkout(copyId, memberId);
            flash.addFlashAttribute("notice", "Copy checked out.");
        } catch (IllegalArgumentException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/loans";
    }

    @PostMapping("/return/{id}")
    public String returnLoan(@PathVariable("id") Long id, RedirectAttributes flash) {
        try {
            loans.returnLoan(id);
            flash.addFlashAttribute("notice", "Copy returned.");
        } catch (IllegalArgumentException e) {
            flash.addFlashAttribute("error", e.getMessage());
        } catch (OptimisticLockingFailureException e) {
            flash.addFlashAttribute("error", "This loan has already been returned.");
        }
        return "redirect:/loans";
    }
}
