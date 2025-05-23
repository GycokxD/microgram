package kg.attractor.microgram.service;

import jakarta.validation.Valid;
import kg.attractor.microgram.dto.UserDto;
import kg.attractor.microgram.models.User;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.Optional;

public interface UserService {
    void registerUser(UserDto userDto);

    UserDto getUserByEmail(String name);

    User findUserByEmail(String email);

    UserDto getUserByUsername(String username);

    UserDto getUserById(Long id);

    void saveImage(String s, Authentication auth);


    void followUser(String followerEmail, String followedUsername);

    void unfollowUser(String followerEmail, String followedUsername);

    int getPostCount(String email);

    int getFollowerCount(String email);

    int getFollowingCount(String email);

    List<UserDto> getAllUsers();

    List<UserDto> searchUsersByFullName(String query);

    List<UserDto> searchUsersByUsername(String query);

    List<UserDto> searchUsersByEmail(String query);

    List<UserDto> searchUsersByNameUsernameOrEmail(String query);

    Optional<UserDto> findUserByUsername(String username);

    List<UserDto> getFollowers(String username);

    List<UserDto> getFollowing(String username);
}
