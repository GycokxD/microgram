package kg.attractor.microgram.controller;

import jakarta.validation.Valid;
import kg.attractor.microgram.dto.UserDto;
import kg.attractor.microgram.exceptions.EmailAlreadyRegisteredException;
import kg.attractor.microgram.exceptions.UsernameAlreadyRegisteredException;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;


    @GetMapping("register")
    public String registerGet(Model model) {
        model.addAttribute("userDto", new UserDto());
        return "auth/register";
    }

    @PostMapping("register")
    public String registerPost(@Valid UserDto userDto, BindingResult bindingResult, Model model) {
        if (!bindingResult.hasErrors()) {
            try {
                userService.registerUser(userDto);
                return "redirect:/auth/login";
            } catch (EmailAlreadyRegisteredException | UsernameAlreadyRegisteredException e) {
                model.addAttribute("error", e.getMessage());
                model.addAttribute("userDto", userDto);
                return "auth/register";
            }
        } else {
            model.addAttribute("userDto", userDto);
            return "auth/register";

        }


    }

    @GetMapping("login")
    public String loginGet(@RequestParam(required = false) boolean error, Model model) {
        if (error) {
            model.addAttribute("error", "Неверная почта или пароль");
        }
        return "auth/login";
    }
}
