package kg.attractor.microgram.controller;

import kg.attractor.microgram.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @PostMapping
    public String post(@RequestParam MultipartFile file, @RequestParam String caption, Authentication auth, RedirectAttributes redirectAttributes) {
        if (!file.isEmpty()) {
            if (file.getOriginalFilename().endsWith(".jpg") || file.getOriginalFilename().endsWith(".png") || file.getOriginalFilename().endsWith(".jpeg")) {
                postService.createPost(file, caption, auth);
            } else {
                redirectAttributes.addFlashAttribute("error", "Файл должен быть в одном из форматов: png jpg jpeg");
            }

        } else {
            redirectAttributes.addFlashAttribute("error", "Картинка не может быть пустой!");
        }

        return "redirect:/profile";

    }
}
