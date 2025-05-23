package kg.attractor.microgram.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommentDto {
    private Long id;
    @NotNull
    @Positive
    private Long postId;
    private Long userId;
    @NotBlank
    private String content;
    private LocalDateTime createdAt;
    private String username;
    private boolean ownComment;
}