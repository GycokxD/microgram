package kg.attractor.microgram.service.impl;


import kg.attractor.microgram.service.ImageService;
import kg.attractor.microgram.service.UserService;
import kg.attractor.microgram.util.FileUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {
    private final UserService userService;
    private final FileUtil fileUtil;
    private final String PATH = "images/";

    @Override
    public void saveImage(MultipartFile file, Authentication auth) {
        log.info("Saving image for user {}", auth.getName());
        String imageName = fileUtil.saveUploadFile(file, PATH);
        userService.saveImage(imageName, auth);
    }

    @Override
    public ResponseEntity<?> findByName(String imageName) {
        log.info("Finding image by name {}", imageName);
        return fileUtil.getOutputFile(imageName, PATH, MediaType.IMAGE_JPEG);
    }
}

