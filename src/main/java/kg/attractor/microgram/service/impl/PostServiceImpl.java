package kg.attractor.microgram.service.impl;

import kg.attractor.microgram.dto.CommentDto;
import kg.attractor.microgram.dto.PostDto;
import kg.attractor.microgram.exceptions.PostNotFoundException;
import kg.attractor.microgram.models.Post;
import kg.attractor.microgram.models.User;
import kg.attractor.microgram.repository.PostRepository;
import kg.attractor.microgram.service.PostService;
import kg.attractor.microgram.service.UserService;
import kg.attractor.microgram.util.FileUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserService userService;
    private final FileUtil fileUtil;
    private final String PATH = "images/";

    @Override
    public void createPost(MultipartFile file, String caption, Authentication auth) {
        String imageName = fileUtil.saveUploadFile(file, PATH);
        Post post = Post.builder()
                .user(userService.findUserByEmail(auth.getName()))
                .imageUrl(imageName)
                .caption(caption)
                .build();
        postRepository.save(post);
    }

    @Override
    public List<PostDto> getPostsByUserEmail(String email) {
        List<Post> posts = postRepository.findAllByUserEmail(email);
        return posts.stream()
                .map(p -> PostDto.builder()
                        .id(p.getId())
                        .userId(p.getUser().getId())
                        .createdAt(p.getCreatedAt())
                        .caption(p.getCaption())
                        .imageUrl(p.getImageUrl())
                        .likeCount(getLikeCount(p.getId()))
                        .build())
                .toList();
    }

    @Override
    public Post findPostById(Long postId) {
        return postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
    }

    @Override
    public void deletePost(Long postId, String email) {
        Post post = postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
        if (post.getUser().getEmail().equals(email)) {
            postRepository.delete(post);
        } else {
            throw new SecurityException("You can only delete your own posts");
        }
    }

    @Override
    public void likePost(Long postId, String email) {
        Post post = postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
        User user = userService.findUserByEmail(email);
        if (!post.getLikes().contains(user)) {
            post.getLikes().add(user);
            postRepository.save(post);
        } else {
            post.getLikes().remove(user);
            postRepository.save(post);
        }
    }
    @Override
    public boolean isLiked(Long postId, String email) {
        User user = userService.findUserByEmail(email);
        Post post = postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
        return post.getLikes().contains(user);
    }



    @Override
    public int getLikeCount(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
        return post.getLikes().size();
    }

    @Override
    public List<CommentDto> getCommentsByPostId(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
        return post.getComments().stream()
                .map(c -> CommentDto.builder()
                        .id(c.getId())
                        .postId(c.getPost().getId())
                        .userId(c.getUser().getId())
                        .content(c.getContent())
                        .createdAt(c.getCreatedAt())
                        .build())
                .sorted(Comparator.comparing(CommentDto::getCreatedAt))
                .toList();
    }
}
