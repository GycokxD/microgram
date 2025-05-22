package kg.attractor.microgram.service;

import kg.attractor.microgram.dto.CommentDto;
import kg.attractor.microgram.dto.PostDto;
import kg.attractor.microgram.models.Post;
import org.springframework.security.core.Authentication;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PostService {
    void createPost(MultipartFile file, String caption, Authentication auth);

    List<PostDto> getPostsByUserEmail(String email);

    Post findPostById(Long postId);

    void deletePost(Long postId, String email);

    void likePost(Long postId, String email);

    void unlikePost(Long postId, String email);

    int getLikeCount(Long postId);

    List<CommentDto> getCommentsByPostId(Long postId);
}
