package kg.attractor.microgram.service;

import jakarta.validation.Valid;
import kg.attractor.microgram.dto.UserDto;
import kg.attractor.microgram.models.User;
import org.springframework.security.core.Authentication;

public interface UserService {
    void registerUser(UserDto userDto);

    UserDto getUserByEmail(String name);

    void saveImage(String s, Authentication auth);

    User findUserByEmail(String email);
}
