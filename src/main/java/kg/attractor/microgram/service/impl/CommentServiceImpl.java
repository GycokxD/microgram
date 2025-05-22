package kg.attractor.microgram.service.impl;

import kg.attractor.microgram.dto.CommentDto;
import kg.attractor.microgram.models.Comment;
import kg.attractor.microgram.models.Post;
import kg.attractor.microgram.repository.CommentRepository;
import kg.attractor.microgram.service.CommentService;
import kg.attractor.microgram.service.PostService;
import kg.attractor.microgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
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
}
