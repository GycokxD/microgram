package kg.attractor.microgram.service.impl;

import kg.attractor.microgram.dto.UserDto;
import kg.attractor.microgram.exceptions.EmailAlreadyRegisteredException;
import kg.attractor.microgram.models.Role;
import kg.attractor.microgram.models.User;
import kg.attractor.microgram.repository.UserRepository;
import kg.attractor.microgram.service.RoleService;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;


    @Override
    public void registerUser(UserDto userDto) {
        Role role = roleService.findRoleByName("user");

        if (!userRepository.existsByEmail(userDto.getEmail())) {
            User user =
                    User.builder()
                            .username(userDto.getUsername())
                            .password(passwordEncoder.encode(userDto.getPassword()))
                            .email(userDto.getEmail())
                            .fullName(userDto.getFullName())
                            .role(role)
                            .enabled(true)
                            .build();
            userRepository.save(user);
        } else {
            throw new EmailAlreadyRegisteredException();
        }


    }
}
