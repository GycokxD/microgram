package kg.attractor.microgram.service;

import jakarta.validation.Valid;
import kg.attractor.microgram.dto.UserDto;
import org.springframework.security.core.Authentication;

public interface UserService {
    void registerUser(UserDto userDto);

    UserDto getUserByEmail(String name);

    void saveImage(String s, Authentication auth);
}
