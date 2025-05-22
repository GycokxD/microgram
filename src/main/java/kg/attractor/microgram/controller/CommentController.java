package kg.attractor.microgram.controller;

import jakarta.validation.Valid;
import kg.attractor.microgram.dto.CommentDto;
import kg.attractor.microgram.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping
    public String addComment(@Valid CommentDto commentDto, BindingResult bindingResult,
                             Model model, Authentication auth, RedirectAttributes redirectAttributes) {
        if (!bindingResult.hasErrors()) {
            commentService.createComment(commentDto, auth);
        } else {
            redirectAttributes.addFlashAttribute("error", "Комментарий не может быть пустым или некорректным!");
        }
        return "redirect:/profile";
    }

    @PostMapping("delete/{commentId}")
    public String deleteComment(@PathVariable Long commentId, Authentication auth,
                                RedirectAttributes redirectAttributes) {
        try {
            commentService.deleteComment(commentId, auth.getName());
        } catch (SecurityException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/profile";
    }
}
