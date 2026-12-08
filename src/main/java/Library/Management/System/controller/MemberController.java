package Library.Management.System.controller;

import Library.Management.System.model.Member;
import Library.Management.System.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/members")
public class MemberController {
    private final MemberService members;

    public MemberController(MemberService members) {
        this.members = members;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("member", new Member());
        return showMembers(model);
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("member", requireMember(id));
        model.addAttribute("memberId", id);
        return showMembers(model);
    }

    @PostMapping({"/add", "/update/{id}"})
    public String save(@PathVariable(value = "id", required = false) Long id,
                       @Valid @ModelAttribute("member") Member member, BindingResult errors, Model model) {
        if (id != null) {
            requireMember(id);
            model.addAttribute("memberId", id);
        }
        if (errors.hasErrors()) {
            return showMembers(model);
        }
        try {
            members.saveMember(id, member);
            return "redirect:/members";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return showMembers(model);
        }
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes flash) {
        try {
            members.deleteMember(id);
            flash.addFlashAttribute("notice", "Member deleted.");
        } catch (IllegalArgumentException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/members";
    }

    private String showMembers(Model model) {
        model.addAttribute("members", members.listMembers());
        return "members";
    }

    private Member requireMember(Long id) {
        return members.findMember(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found."));
    }
}
