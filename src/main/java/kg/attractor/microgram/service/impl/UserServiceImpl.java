package kg.attractor.microgram.service.impl;

import kg.attractor.microgram.dto.UserDto;
import kg.attractor.microgram.exceptions.EmailAlreadyRegisteredException;
import kg.attractor.microgram.exceptions.UserNotFoundException;
import kg.attractor.microgram.exceptions.UsernameAlreadyRegisteredException;
import kg.attractor.microgram.models.Role;
import kg.attractor.microgram.models.User;
import kg.attractor.microgram.repository.PostRepository;
import kg.attractor.microgram.repository.UserRepository;
import kg.attractor.microgram.service.RoleService;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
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

    @Override
    public List<UserDto> searchUsersByFullName(String query) {
        if (query == null || query.trim().isEmpty()) {
            log.debug("Full name search query is empty, returning empty list");
            return List.of();
        }
        String searchPattern = "%" + query.trim().toLowerCase() + "%";
        log.debug("Searching users by full name with query: {}", query);
        return userRepository.findByFullNameContainingIgnoreCase(searchPattern)
                .stream()
                .map(u -> UserDto.builder()
                        .id(u.getId())
                        .username(u.getUsername())
                        .fullName(u.getFullName())
                        .avatarUrl(u.getAvatarUrl())
                        .build())
                .toList();
    }

    @Override
    public List<UserDto> searchUsersByUsername(String query) {
        if (query == null || query.trim().isEmpty()) {
            log.debug("Username search query is empty, returning empty list");
            return List.of();
        }
        String searchPattern = "%" + query.trim().toLowerCase() + "%";
        log.debug("Searching users by username with query: {}", query);
        return userRepository.findByUsernameContainingIgnoreCase(searchPattern)
                .stream()
                .map(u -> UserDto.builder()
                        .id(u.getId())
                        .username(u.getUsername())
                        .fullName(u.getFullName())
                        .avatarUrl(u.getAvatarUrl())
                        .build())
                .toList();
    }

    @Override
    public List<UserDto> searchUsersByEmail(String query) {
        if (query == null || query.trim().isEmpty()) {
            log.debug("Email search query is empty, returning empty list");
            return List.of();
        }
        String searchPattern = "%" + query.trim().toLowerCase() + "%";
        log.debug("Searching users by email with query: {}", query);
        return userRepository.findByEmailContainingIgnoreCase(searchPattern)
                .stream()
                .map(u -> UserDto.builder()
                        .id(u.getId())
                        .username(u.getUsername())
                        .fullName(u.getFullName())
                        .avatarUrl(u.getAvatarUrl())
                        .build())
                .toList();
    }

    @Override
    public List<UserDto> searchUsersByNameUsernameOrEmail(String query) {
        if (query == null || query.trim().isEmpty()) {
            log.debug("Combined search query is empty, returning empty list");
            return List.of();
        }
        String searchPattern = "%" + query.trim().toLowerCase() + "%";
        log.debug("Combined search with query: {}", query);
        List<UserDto> results = userRepository.findByNameUsernameOrEmailContainingIgnoreCase(searchPattern)
                .stream()
                .map(u -> UserDto.builder()
                        .id(u.getId())
                        .username(u.getUsername())
                        .fullName(u.getFullName())
                        .avatarUrl(u.getAvatarUrl())
                        .build())
                .toList();
        log.debug("Found {} unique users for query: {}", results.size(), query);
        return results;
    }

    @Override
    public Optional<UserDto> findUserByUsername(String username) {
        log.debug("Finding user by username: {}", username);
        return userRepository.findByUsername(username)
                .map(u -> UserDto.builder()
                        .id(u.getId())
                        .username(u.getUsername())
                        .fullName(u.getFullName())
                        .avatarUrl(u.getAvatarUrl())
                        .build());
    }

    @Override
    public List<UserDto> getFollowers(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(UserNotFoundException::new);
        return user.getFollowers().stream()
                .map(this::convertToDto)
                .toList();
    }

    @Override
    public List<UserDto> getFollowing(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(UserNotFoundException::new);
        return user.getFollowing().stream()
                .map(this::convertToDto)
                .toList();
    }

    private UserDto convertToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .avatarUrl(user.getAvatarUrl())
                .build();
    }
}
