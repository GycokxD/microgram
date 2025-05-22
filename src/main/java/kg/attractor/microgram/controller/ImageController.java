package kg.attractor.microgram.controller;



import kg.attractor.microgram.service.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("images")
@RequiredArgsConstructor
public class ImageController {
    private final ImageService imageService;

    @GetMapping("{imageName}")
    public ResponseEntity<?> getImage(@PathVariable String imageName) {
        return imageService.findByName(imageName);
    }

    @PostMapping
    public String uploadImage(@RequestParam MultipartFile file, Authentication auth,
                              RedirectAttributes redirectAttributes) {
        if (!file.isEmpty() && (file.getOriginalFilename().endsWith(".jpg") ||
                file.getOriginalFilename().endsWith(".png") ||
                file.getOriginalFilename().endsWith(".jpeg"))) {
            imageService.saveImage(file, auth);
        } else {
            redirectAttributes.addFlashAttribute("error", "Файл должен быть в формате: png, jpg, jpeg");
        }
        return "redirect:/profile";
    }
}
