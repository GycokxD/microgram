package kg.attractor.microgram.service.impl;

import kg.attractor.microgram.dto.FeedPostDto;
import kg.attractor.microgram.models.Post;
import kg.attractor.microgram.models.User;
import kg.attractor.microgram.repository.PostRepository;
import kg.attractor.microgram.service.FeedService;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedServiceImpl implements FeedService {
    private final PostRepository postRepository;
    private final UserService userService;

    @Override
    public List<FeedPostDto> getFeedPosts(String email) {
        User user = userService.findUserByEmail(email);
        List<User> following = user.getFollowing();
        List<Post> posts = following.stream()
                .flatMap(u -> postRepository.findAllByUserEmail(u.getEmail()).stream())
                .sorted(Comparator.comparing(Post::getCreatedAt, Comparator.reverseOrder()))
                .toList();
        return posts.stream()
                .map(p -> FeedPostDto.builder()
                        .id(p.getId())
                        .imageUrl(p.getImageUrl())
                        .caption(p.getCaption())
                        .createdAt(p.getCreatedAt())
                        .likeCount(p.getLikes().size())
                        .LikedByCurrentUser(p.getLikes().contains(user))
                        .userUsername(p.getUser().getUsername())
                        .userFullName(p.getUser().getFullName())
                        .userAvatarUrl(p.getUser().getAvatarUrl())
                        .build())
                .toList();
    }
}
