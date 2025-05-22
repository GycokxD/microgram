package kg.attractor.microgram.controller;



import kg.attractor.microgram.service.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    public String uploadImage(MultipartFile file, Authentication auth) {
        imageService.saveImage(file, auth);
        return "redirect:/profile";
    }
}
