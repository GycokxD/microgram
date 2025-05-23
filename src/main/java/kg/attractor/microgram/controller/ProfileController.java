package kg.attractor.microgram.controller;

import kg.attractor.microgram.dto.PostDto;
import kg.attractor.microgram.dto.UserDto;
import kg.attractor.microgram.exceptions.UserNotFoundException;
import kg.attractor.microgram.service.PostService;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping()
@RequiredArgsConstructor
@Slf4j
public class ProfileController {
    private final UserService userService;
    private final PostService postService;

    @GetMapping("search")
    public String searchUsers(@RequestParam(name = "query", required = false) String query, Model model) {
        log.debug("Search request with query: {}", query);
        model.addAttribute("query", query);
        model.addAttribute("users", userService.searchUsersByNameUsernameOrEmail(query));
        return "search/search";
    }

    @GetMapping("/profile")
    public String showOwnProfile(Authentication authentication, Model model) {
        String email = authentication.getName();
        return showProfile(email, email, model);
    }

    @GetMapping("/profile/{username}")
    public String showUserProfile(@PathVariable String username, Authentication authentication, Model model) {
        String currentUserEmail = authentication == null ? "" : authentication.getName();
        UserDto user = userService.getUserByUsername(username);
        if (user == null) {
            return "redirect:/profile";
        }
        return showProfile(user.getEmail(), currentUserEmail, model);
    }

    private String showProfile(String profileEmail, String currentUserEmail, Model model) {
        UserDto user = userService.getUserByEmail(profileEmail);
        if (user == null) {
            return "redirect:/profile";
        }
        List<PostDto> posts = postService.getPostsByUserEmail(profileEmail);
        int postCount = userService.getPostCount(profileEmail);
        int followerCount = userService.getFollowerCount(profileEmail);
        int followingCount = userService.getFollowingCount(profileEmail);
        boolean isOwnProfile = profileEmail.equals(currentUserEmail);
        boolean isFollowing;
        if (!currentUserEmail.isBlank()) {
            isFollowing = isOwnProfile ? false : userService.findUserByEmail(currentUserEmail)
                    .getFollowing()
                    .stream()
                    .anyMatch(u -> u.getEmail().equals(profileEmail));
            for (PostDto post : posts) {
                if (postService.isLiked(post.getId(), currentUserEmail)) {
                    post.setLiked(true);
                }
            }
        } else {
            isFollowing = false;
        }
//        if (!currentUserEmail.isBlank()) {
//
//        }
        model.addAttribute("user", user);
        model.addAttribute("posts", posts);
        model.addAttribute("postCount", postCount);
        model.addAttribute("followerCount", followerCount);
        model.addAttribute("followingCount", followingCount);
        model.addAttribute("isOwnProfile", isOwnProfile);
        model.addAttribute("isFollowing", isFollowing);

        return "profile/profile";
    }

    @PostMapping("/profile/follow/{username}")
    public String followUser(@PathVariable String username, Authentication authentication) {
        userService.followUser(authentication.getName(), username);
        return "redirect:/profile/" + username;
    }

    @PostMapping("/profile/unfollow/{username}")
    public String unfollowUser(@PathVariable String username, Authentication authentication) {
        userService.unfollowUser(authentication.getName(), username);
        return "redirect:/profile/" + username;
    }

    @GetMapping("/profile/{username}/followers")
    public String showFollowers(@PathVariable String username, Model model) {
        List<UserDto> followers = userService.getFollowers(username);
        model.addAttribute("users", followers);
        model.addAttribute("title", "Followers");
        model.addAttribute("backUrl", "/profile/" + username);
        return "users/list";
    }

    @GetMapping("/profile/{username}/following")
    public String showFollowing(@PathVariable String username, Model model) {
        List<UserDto> following = userService.getFollowing(username);
        model.addAttribute("users", following);
        model.addAttribute("title", "Following");
        model.addAttribute("backUrl", "/profile/" + username);
        return "users/list";
    }
}
