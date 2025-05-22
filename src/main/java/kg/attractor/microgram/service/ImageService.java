package kg.attractor.microgram.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.multipart.MultipartFile;

public interface ImageService {
    void saveImage(MultipartFile file, Authentication auth);

    ResponseEntity<?> findByName(String imageName);
}
