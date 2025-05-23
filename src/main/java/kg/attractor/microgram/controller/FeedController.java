package kg.attractor.microgram.controller;

import kg.attractor.microgram.service.CommentService;
import kg.attractor.microgram.service.FeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/feed")
@RequiredArgsConstructor
public class FeedController {
    private final FeedService feedService;
    private final CommentService commentService;

    @GetMapping
    public String showFeed(Authentication authentication, Model model) {
        if (authentication != null) {
        String email = authentication.getName();
        var posts = feedService.getFeedPosts(email);
        posts.forEach(post -> model.addAttribute("post_comments_" + post.getId(),
                commentService.getCommentsByPostId(post.getId())));
        model.addAttribute("posts", posts);
        return "feed/feed";
        }
        else return "redirect:/auth/login";
    }
}
