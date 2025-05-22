package kg.attractor.microgram.controller;

import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("profile")
@RequiredArgsConstructor
public class ProfileController {
    private final UserService userService;

    @GetMapping
    public String profile(Model model, Authentication auth) {
        if (auth == null) {
            return "redirect:/auth/login";
        }
        model.addAttribute("user", userService.getUserByEmail(auth.getName()));
        return "profile/profile";

    }
}
