package kg.attractor.microgram.service.impl;

import kg.attractor.microgram.dto.CommentDto;
import kg.attractor.microgram.models.Comment;
import kg.attractor.microgram.models.Post;
import kg.attractor.microgram.repository.CommentRepository;
import kg.attractor.microgram.service.CommentService;
import kg.attractor.microgram.service.PostService;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final PostService postService;
    private final UserService userService;

    @Override
    public void createComment(CommentDto commentDto, Authentication auth) {
        Comment comment = Comment.builder()
                .user(userService.findUserByEmail(auth.getName()))
                .post(postService.findPostById(commentDto.getPostId()))
                .content(commentDto.getContent())
                .createdAt(LocalDateTime.now())
                .build();
        commentRepository.save(comment);
    }

    @Override
    public void deleteComment(Long commentId, String email) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        Post post = comment.getPost();
        if (post.getUser().getEmail().equals(email)) {
            commentRepository.delete(comment);
        } else {
            throw new SecurityException("You can only delete comments under your own posts");
        }
    }

    @Override
    public List<CommentDto> getCommentsByPostId(Long postId) {
        List<Comment> comments = commentRepository.findAllByPost_Id(postId);
        String postOwnerEmail = null;
        try {
            Post post = postService.findPostById(postId);
            if (post != null && post.getUser() != null) {
                postOwnerEmail = post.getUser().getEmail();
            }
        } catch (Exception e) {
            log.error("Failed to retrieve post owner email for postId: {}", postId, e);
        }
        final String finalPostOwnerEmail = postOwnerEmail;
        return comments.stream()
                .map(c -> {
                    boolean ownComment = false;
                    if (finalPostOwnerEmail != null && c.getPost() != null && c.getPost().getUser() != null) {
                        ownComment = c.getPost().getUser().getEmail().equals(finalPostOwnerEmail);
                    }
                    log.debug("Comment ID: {}, ownComment: {}, postOwnerEmail: {}, commentPostUserEmail: {}",
                            c.getId(), ownComment, finalPostOwnerEmail,
                            c.getPost() != null && c.getPost().getUser() != null ? c.getPost().getUser().getEmail() : "null");
                    return CommentDto.builder()
                            .id(c.getId())
                            .postId(c.getPost().getId())
                            .content(c.getContent())
                            .userId(c.getUser().getId())
                            .username(c.getUser().getUsername())
                            .createdAt(c.getCreatedAt() != null ? c.getCreatedAt() : LocalDateTime.now())
                            .ownComment(ownComment)
                            .build();
                })
                .toList();
    }
}
