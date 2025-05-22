package kg.attractor.microgram.service;

import jakarta.validation.Valid;
import kg.attractor.microgram.dto.CommentDto;
import org.springframework.security.core.Authentication;

public interface CommentService {
    void createComment(CommentDto commentDto, Authentication auth);

    void deleteComment(Long commentId, String email);
}
