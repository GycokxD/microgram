package kg.attractor.microgram.service.impl;

import kg.attractor.microgram.dto.UserDto;
import kg.attractor.microgram.exceptions.EmailAlreadyRegisteredException;
import kg.attractor.microgram.models.Role;
import kg.attractor.microgram.models.User;
import kg.attractor.microgram.repository.UserRepository;
import kg.attractor.microgram.service.RoleService;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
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

    @Override
    public UserDto getUserByEmail(String name) {
        User user = userRepository.findByEmail(name).orElse(null);
        return UserDto.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .bio(user.getBio())
                .avatarUrl(user.getAvatarUrl())
                .roleId(user.getRole().getId())
                .build();
    }

    @Override
    public void saveImage(String s, Authentication auth) {
        User user = userRepository.findByEmail(auth.getName()).orElse(null);
        user.setAvatarUrl(s);
        userRepository.save(user);
    }
    @Override
    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
}
