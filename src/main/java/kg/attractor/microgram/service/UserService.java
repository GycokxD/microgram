package kg.attractor.microgram.service;

import jakarta.validation.Valid;
import kg.attractor.microgram.dto.UserDto;

public interface UserService {
    void registerUser(UserDto userDto);
}
