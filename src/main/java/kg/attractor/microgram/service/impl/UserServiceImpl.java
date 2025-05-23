package kg.attractor.microgram.service.impl;

import kg.attractor.microgram.dto.UserDto;
import kg.attractor.microgram.exceptions.EmailAlreadyRegisteredException;
import kg.attractor.microgram.exceptions.UsernameAlreadyRegisteredException;
import kg.attractor.microgram.models.Role;
import kg.attractor.microgram.models.User;
import kg.attractor.microgram.repository.PostRepository;
import kg.attractor.microgram.repository.UserRepository;
import kg.attractor.microgram.service.RoleService;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;

    @Override
    public void registerUser(UserDto userDto) {
        Role role = roleService.findRoleByName("user");
        if (!userRepository.existsByEmail(userDto.getEmail())) {
            if (!userRepository.existsByUsername(userDto.getUsername())) {
                User user = User.builder()
                        .username(userDto.getUsername())
                        .password(passwordEncoder.encode(userDto.getPassword()))
                        .email(userDto.getEmail())
                        .fullName(userDto.getFullName())
                        .role(role)
                        .enabled(true)
                        .build();
                userRepository.save(user);
            } else {
                throw new UsernameAlreadyRegisteredException();
            }

        } else {
            throw new EmailAlreadyRegisteredException();
        }
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) return null;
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
    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public UserDto getUserByUsername(String username) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return null;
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
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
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
    public void saveImage(String imageUrl, Authentication auth) {
        User user = userRepository.findByEmail(auth.getName()).orElseThrow();
        user.setAvatarUrl(imageUrl);
        userRepository.save(user);
    }

    @Override
    public void followUser(String followerEmail, String followedUsername) {
        User follower = userRepository.findByEmail(followerEmail).orElseThrow();
        User followed = userRepository.findByUsername(followedUsername).orElseThrow();
        if (!follower.getFollowing().contains(followed)) {
            follower.getFollowing().add(followed);
            followed.getFollowers().add(follower);
            userRepository.save(follower);
            userRepository.save(followed);
        }
    }

    @Override
    public void unfollowUser(String followerEmail, String followedUsername) {
        User follower = userRepository.findByEmail(followerEmail).orElseThrow();
        User followed = userRepository.findByUsername(followedUsername).orElseThrow();
        follower.getFollowing().remove(followed);
        followed.getFollowers().remove(follower);
        userRepository.save(follower);
        userRepository.save(followed);
    }

    @Override
    public int getPostCount(String email) {
        return postRepository.countByUserEmail(email);
    }

    @Override
    public int getFollowerCount(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return user.getFollowers().size();
    }

    @Override
    public int getFollowingCount(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return user.getFollowing().size();
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> UserDto.builder()
                        .username(user.getUsername())
                        .email(user.getEmail())
                        .fullName(user.getFullName())
                        .bio(user.getBio())
                        .avatarUrl(user.getAvatarUrl())
                        .roleId(user.getRole().getId())
                        .build())
                .toList();
    }
}
